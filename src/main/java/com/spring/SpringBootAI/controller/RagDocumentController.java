package com.spring.SpringBootAI.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

import static org.springframework.ai.chat.client.advisor.api.MemoryAdvisor.CONVERSATION_ID;

@RestController
@RequestMapping("/api/rag")
public class RagDocumentController {
    private final ChatClient chatClient;
    private final VectorStore vectorStore;

    @Value("classpath:/promptTemplates/systemPromptTemplate.st")
    Resource policyTemplate;

    public RagDocumentController(@Qualifier("chatMemoryChatClient")ChatClient chatClient, VectorStore vectorStore) {
        this.chatClient = chatClient;
        this.vectorStore = vectorStore;
    }

    /** topK: The maximum number of most relevant documents or chunks retrieved for a query. For example, topK=5 retrieves the five closest matches.
     •
     Similarity threshold: The minimum similarity score required for a result to be considered relevant. Results below the threshold are discarded.
     *
     * @param username
     * @param message
     * @return
     */
    @GetMapping("/document/chat")
    public ResponseEntity<String> documentChat(@RequestHeader("username") String username,
                                               @RequestParam("message") String message) {
               SearchRequest searchRequest =
                SearchRequest.builder().query(message)
                        .topK(3)
                        .similarityThreshold(0.5)
                        .build();
        List<Document> similarDocs =  vectorStore.similaritySearch(searchRequest);
        String similarContext = similarDocs.stream()
                .map(Document::getText)
                .collect(Collectors.joining(System.lineSeparator()));

        String answer = chatClient.prompt()
                .system(promptSystemSpec -> promptSystemSpec.text(policyTemplate)
                                .param("documents", similarContext))
                .advisors(advisorSpec -> advisorSpec.param(CONVERSATION_ID, username))
                .user(message)
                .call()
                .content();
        return ResponseEntity.ok(answer);
    }

    /**
     * we can use the RetrievalAugmentationAdvisor to retrieve relevant documents from the vector store and include them as context for the chat model.
     * This allows the chat model to answer questions based on the content of the documents stored in
     *  the vector store, enabling retrieval-augmented generation (RAG) capabilities.
     *  we don't need to explicitly retrieve documents in the controller method, as the RetrievalAugmentationAdvisor handles that automatically.
     *  we dont need to create a SearchRequest or perform a similarity search in the controller method, as the RetrievalAugmentationAdvisor handles that automatically.
     *  also dont need to create a system prompt with the retrieved documents, as the RetrievalAugmentationAdvisor handles that automatically.
     * @param username
     * @param message
     * @return
     */
    @GetMapping("/document/retrieval-chat")
    public ResponseEntity<String> retrievalDocumentChat(@RequestHeader("username") String username,
                                                        @RequestParam("message") String message) {

        String answer = chatClient.prompt()

                .advisors(advisorSpec -> advisorSpec.param(CONVERSATION_ID, username))
                .user(message)
                .call()
                .content();
        return ResponseEntity.ok(answer);
    }

}
