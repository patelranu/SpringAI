package com.spring.SpringBootAI.service;

import jakarta.annotation.PostConstruct;
import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;

//@Component
public class RandomDataLoader {

    private final VectorStore vectorStore;

    public RandomDataLoader(VectorStore vectorStore) {
        this.vectorStore = vectorStore;
    }

    @PostConstruct
    public void loadRandomData() {
        List<Document> documents = List.of(
                Document.builder()
                        .id("9f3a5b2c-7d14-4e68-9a31-2c5e8b0d6f42")
                        .text("Java is an object-oriented programming language used to build applications across platforms.")
                        .metadata(Map.of("category", "java", "source", "sample-data"))
                        .build(),
                Document.builder()
                        .id("3c8d1e74-5a29-4b6f-8d02-7e1a9c4b5f30")
                        .text("Spring Boot simplifies the development of standalone, production-ready Spring applications.")
                        .metadata(Map.of("category", "spring", "source", "sample-data"))
                        .build(),
                Document.builder()
                        .id("6a2f9c81-3e57-4d0b-a614-8f2c5e7b9031")
                        .text("A vector store stores embedded documents and supports similarity search over application knowledge.")
                        .metadata(Map.of("category", "ai", "source", "sample-data"))
                        .build()
        );

        vectorStore.add(documents);
    }
}
