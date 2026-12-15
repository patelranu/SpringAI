//package com.spring.SpringBootAI.service;
//
//import jakarta.annotation.PostConstruct;
//import org.springframework.ai.document.Document;
//import org.springframework.ai.vectorstore.VectorStore;
//import org.springframework.stereotype.Component;
//
//import java.util.List;
//import java.util.Map;
//
//@Component
//public class RandomDataLoader {
//
//    private final VectorStore vectorStore;
//
//    public RandomDataLoader(VectorStore vectorStore) {
//        this.vectorStore = vectorStore;
//    }
//
//    @PostConstruct
//    public void loadRandomData() {
//        List<Document> documents = List.of(
//                Document.builder()
//                        .id("java-basics")
//                        .text("Java is an object-oriented programming language used to build applications across platforms.")
//                        .metadata(Map.of("category", "java", "source", "sample-data"))
//                        .build(),
//                Document.builder()
//                        .id("spring-boot-basics")
//                        .text("Spring Boot simplifies the development of standalone, production-ready Spring applications.")
//                        .metadata(Map.of("category", "spring", "source", "sample-data"))
//                        .build(),
//                Document.builder()
//                        .id("vector-store-basics")
//                        .text("A vector store stores embedded documents and supports similarity search over application knowledge.")
//                        .metadata(Map.of("category", "ai", "source", "sample-data"))
//                        .build()
//        );
//
//        vectorStore.add(documents);
//    }
//}
