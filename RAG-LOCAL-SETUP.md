# RAG: implementation and local setup

This project includes a small Retrieval-Augmented Generation (RAG) example. It uses Ollama for chat and embeddings, Qdrant to store and search vectors, and Spring AI to connect the pieces.

## How the RAG flow works

1. `RandomDataLoader` creates three sample documents and adds them to the Spring AI `VectorStore` when the application starts.
2. Spring AI asks the Ollama embedding model `mxbai-embed-large` to turn each document into a vector. Qdrant stores the vectors, document text, and metadata in the `ragdatabase` collection.
3. A client sends a question to `GET /api/rag?msg=...`.
4. `RagController` embeds the question, searches Qdrant for up to three similar documents (similarity threshold `0.5`), and joins the matching text into a context.
5. The controller sends the context and question to the Ollama chat model `qwen2.5:0.5b`. The system prompt instructs the model to answer from the supplied documents and to say when the information is unavailable.

The sample documents are in `src/main/java/com/spring/SpringBootAI/service/RandomDataLoader.java`. Their IDs are UUIDs because Qdrant requires UUID-formatted point IDs in this configuration. The loader uses the same IDs on each startup, so the sample entries are upserted rather than assigned new IDs each time.

## Prerequisites

- Windows with Docker Desktop installed and running.
- Java 17.
- IntelliJ IDEA with this Gradle project imported.
- Ollama installed and running locally.

### Verify Docker Desktop and the Docker CLI

Start Docker Desktop and wait until it reports that the engine is running. Then open PowerShell or IntelliJ's Terminal and check that Docker and the Compose plugin are available:

```powershell
docker --version
docker info
docker ps
docker ps -a
docker compose version
```

`docker info` should show server details, not just client details. `docker ps` lists running containers, while `docker ps -a` also lists stopped containers.

If PowerShell says `docker` is not recognized, check whether the Docker CLI exists at this common per-user installation path:

```powershell
Test-Path 'C:\Users\Dell\AppData\Local\Programs\DockerDesktop\resources\bin\docker.exe'
& 'C:\Users\Dell\AppData\Local\Programs\DockerDesktop\resources\bin\docker.exe' --version
```

The path contains a specific Windows user name and may differ on your machine. If it exists, you can use the full path to check the CLI; otherwise, locate `docker.exe` in your Docker Desktop installation or repair/reinstall Docker Desktop. Ensure its CLI directory is on `PATH` if you want to use the `docker` command without the full path.

### Troubleshoot Docker containers not starting

If Docker Desktop cannot start its Linux container engine, first check that hardware virtualization is enabled in your computer's BIOS/UEFI and that Docker Desktop is configured to use the WSL 2 backend. Then open **PowerShell as Administrator** and run these commands one at a time:

```powershell
dism.exe /online /enable-feature /featurename:Microsoft-Windows-Subsystem-Linux /all /norestart
dism.exe /online /enable-feature /featurename:VirtualMachinePlatform /all /norestart
bcdedit /set hypervisorlaunchtype auto
```

Restart Windows after enabling these features. Once it is back up, check WSL from a regular PowerShell window:

```powershell
wsl --status
wsl -l -v
```

If WSL reports that it needs an update, run `wsl --update` from an elevated PowerShell window, then restart Docker Desktop. These commands change Windows optional-feature and boot settings; run them only when Docker's WSL 2 engine is failing, and follow any organization or device-administrator policy that applies to your computer.

The configured models must be available to the same Ollama instance that the application uses. From PowerShell, pull them once:

```powershell
ollama pull qwen2.5:0.5b
ollama pull mxbai-embed-large
ollama list
```

The chat model generates the answer; the embedding model is required for vector-store initialization and similarity search. If startup reports `model 'mxbai-embed-large' not found`, it usually means that model has not been pulled into the Ollama instance reachable at `http://localhost:11434`.

## Start Qdrant locally

Open Docker Desktop, then in IntelliJ's Terminal (or PowerShell) at the project root run:

```powershell
docker compose up -d qdrant
docker compose ps
```

The repository's `compose.yml` runs Qdrant and exposes:

- `6333` for Qdrant's HTTP API and dashboard.
- `6334` for gRPC, which the Spring AI Qdrant vector store is configured to use.

The dashboard is available at [http://localhost:6333/dashboard](http://localhost:6333/dashboard). Spring AI creates the `ragdatabase` collection on startup because `spring.ai.vectorstore.qdrant.initialize-schema=true`.

This project also has Spring Boot Docker Compose support on its development classpath. When starting the application, Spring Boot may discover `compose.yml` and manage the service lifecycle. The property `spring.docker.compose.stop.command=down` configures the Compose stop command; therefore, the Qdrant container may be stopped and removed when the application exits. Start it again with `docker compose up -d qdrant` when needed. No persistent Qdrant volume is declared in `compose.yml`, so data in the container can be lost when it is removed.

## Run from IntelliJ IDEA

1. Open the repository root as a Gradle project and allow Gradle to sync.
2. Set the project Gradle JVM / project SDK to Java 17.
3. Ensure Docker Desktop and Ollama are running and both Ollama models have been pulled.
4. Start Qdrant with the commands above, unless Spring Boot Compose is managing it for you.
5. In the Gradle tool window, run **Tasks > application > bootRun**, or run `SpringBootAiApplication` from `src/main/java/com/spring/SpringBootAI/SpringBootAiApplication.java`.
6. Wait for the application to finish starting. A Qdrant connection failure usually means Qdrant is not running or port `6334` is unavailable; an Ollama 404 for a model means that model is missing from the Ollama server.

The relevant configuration is in `src/main/resources/application.properties`:

```properties
spring.ai.ollama.chat.model=qwen2.5:0.5b
spring.ai.ollama.embedding.model=mxbai-embed-large
spring.ai.vectorstore.qdrant.host=localhost
spring.ai.vectorstore.qdrant.port=6334
spring.ai.vectorstore.qdrant.collection-name=ragdatabase
```

## Try the RAG endpoint

Once the application is running, call the endpoint from a browser or PowerShell:

```powershell
Invoke-RestMethod -Uri 'http://localhost:8080/api/rag?msg=What%20is%20Java%3F'
```

The endpoint should return a generated answer based on matching sample documents. The OpenAPI UI, if enabled, is at [http://localhost:8080/swagger-ui/index.html](http://localhost:8080/swagger-ui/index.html).

## IntelliJ and the vector database

Qdrant is the application's vector database, but it is not a JDBC relational database. IntelliJ's Database tool window is intended for database connections such as PostgreSQL or MySQL and does not connect to Qdrant as a normal SQL data source. To inspect or manage this local Qdrant instance, use its dashboard at `http://localhost:6333/dashboard`, its HTTP API, or the Docker tool window to monitor the container. The application connects to Qdrant through the Spring AI Qdrant starter and the host/port settings above; there is no separate IntelliJ database integration required.

## Stop local services

To stop and remove the Qdrant container manually:

```powershell
docker compose down
```

Ollama is a separate local service and is managed independently from Docker Compose.
