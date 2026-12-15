# Ollama setup for local development

This guide covers installing Ollama on Windows, downloading the models used by this Spring AI project, trying the chat model in Command Prompt, and forcing CPU inference if automatic GPU selection causes problems.

## 1. Install Ollama

1. Download and install Ollama for Windows from [ollama.com/download/windows](https://ollama.com/download/windows).
2. Open Command Prompt and verify that the CLI is available:

   ```cmd
   ollama --version
   ```

Ollama normally starts its local server automatically after installation. The server listens at `http://localhost:11434`, which is the default Ollama address used by this project.

## 2. Download the project models

Open Command Prompt and pull both the chat model and the embedding model:

```cmd
ollama pull qwen2.5:0.5b
ollama pull mxbai-embed-large
ollama list
```

The project uses `qwen2.5:0.5b` to generate chat responses and `mxbai-embed-large` to embed text for Qdrant. Both models need to be installed in the Ollama instance that the Spring Boot application can reach. If the application reports `model 'mxbai-embed-large' not found`, pull that model and verify it appears in `ollama list`.

## 3. Open an interactive chat

Run this in Command Prompt:

```cmd
ollama run qwen2.5:0.5b
```

Ollama downloads the model if it is not already present, then opens an interactive chat in the terminal. Type a prompt and press Enter to chat. Enter `/bye` to exit.

## 4. Force CPU inference if GPU selection causes problems

If Ollama has trouble selecting or initializing CUDA, force CPU inference for the Ollama server:

1. Quit Ollama completely from the Windows system tray. Confirm it is not already running; otherwise, the new server may fail because port `11434` is in use.
2. Open **Command Prompt**. The following `set` syntax is for Command Prompt, not PowerShell.
3. Set the environment variables and start the server in that window:

   ```cmd
   set OLLAMA_LLM_LIBRARY=cpu_avx2
   set CUDA_VISIBLE_DEVICES=-1
   ollama serve
   ```

   Keep this window open while using Ollama. `ollama serve` runs in the foreground. These variables apply to this server process and are not saved permanently.
4. Open a **second** Command Prompt window and use the running server:

   ```cmd
   ollama list
   ollama run qwen2.5:0.5b
   ```

   The Spring Boot app can also connect to the server at `http://localhost:11434` while the first window remains open.

`cpu_avx2` requires a CPU that supports AVX2. If the forced library is unavailable on your machine, remove the `OLLAMA_LLM_LIBRARY` line and try again with only `CUDA_VISIBLE_DEVICES=-1`, or consult Ollama's current documentation for supported CPU backends. CPU inference may be slower than GPU inference.

To return to normal GPU selection, stop the foreground server with **Ctrl+C**, close that Command Prompt, and start Ollama normally from the Start menu or system tray.

## Troubleshooting

- **`ollama` is not recognized:** Restart Command Prompt after installation. If it is still not recognized, check that the Ollama installation directory is on your Windows `PATH`, or repair/reinstall Ollama.
- **The server cannot start because the address is already in use:** Quit the Ollama app from the system tray and confirm another `ollama serve` process is not running before starting the CPU-only server.
- **Spring reports an Ollama 404 for a model:** Pull the exact model name from the error and confirm it is listed by `ollama list` for the Ollama server at `localhost:11434`.
- **Chat works but RAG startup fails:** The chat and embedding models are separate. Make sure both `qwen2.5:0.5b` and `mxbai-embed-large` are installed.
