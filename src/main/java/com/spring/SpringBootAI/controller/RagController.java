//package com.spring.SpringBootAI.controller;
//
//import io.swagger.v3.oas.annotations.Operation;
//import io.swagger.v3.oas.annotations.responses.ApiResponse;
//import io.swagger.v3.oas.annotations.responses.ApiResponses;
//import org.springframework.ai.chat.client.ChatClient;
//import org.springframework.ai.document.Document;
//import org.springframework.ai.vectorstore.SearchRequest;
//import org.springframework.ai.vectorstore.VectorStore;
//import org.springframework.beans.factory.annotation.Qualifier;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RequestParam;
//import org.springframework.web.bind.annotation.RestController;
//
//import java.util.List;
//import java.util.stream.Collectors;
//
//@RestController
//@RequestMapping("/api/rag")
//public class RagController {
//    private static final int TOP_K = 3;
//    private static final double SIMILARITY_THRESHOLD = 0.5;
//
//    private final ChatClient chatClient;
//    private final VectorStore vectorStore;
//
//    public RagController(
//            @Qualifier("ollamaChatClient") ChatClient chatClient,
//            VectorStore vectorStore) {
//        this.chatClient = chatClient;
//        this.vectorStore = vectorStore;
//    }
//
//    @Operation(
//            summary = "Ask a question using documents from the vector store",
//            description = "Retrieves relevant documents from Qdrant and includes them as context for the chat model.")
//    @ApiResponses({
//            @ApiResponse(responseCode = "200", description = "RAG answer generated successfully"),
//            @ApiResponse(responseCode = "400", description = "Message is missing")
//    })
//    @GetMapping
//    public String chat(@RequestParam("msg") String message) {
//        SearchRequest searchRequest = SearchRequest.builder()
//                .query(message)
//                .topK(TOP_K)
//                .similarityThreshold(SIMILARITY_THRESHOLD)
//                .build();
//
//        List<Document> relevantDocuments = vectorStore.similaritySearch(searchRequest);
//        String context = relevantDocuments.stream()
//                .map(Document::getText)
//                .collect(Collectors.joining("\n\n"));
//
//        if (context.isBlank()) {
//            context = "No relevant documents were found in the vector store.";
//        }
//
//        return chatClient
//                .prompt()
//                .system("""
//                        Use the following documents as the source of truth.
//                        If the documents do not contain the answer, say that the information is unavailable.
//
//                        Documents:
//                        %s
//                        """.formatted(context))
//                .user(message)
//                .call()
//                .content();
//    }
//}
