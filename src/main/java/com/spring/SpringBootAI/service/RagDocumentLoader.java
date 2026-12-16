package com.spring.SpringBootAI.service;

import jakarta.annotation.PostConstruct;
import org.springframework.ai.document.Document;
import org.springframework.ai.reader.tika.TikaDocumentReader;
import org.springframework.ai.transformer.splitter.TextSplitter;
import org.springframework.ai.transformer.splitter.TokenTextSplitter;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Component;

import java.util.List;
@Component
public class RagDocumentLoader {

    private final VectorStore vectorStore;
    @Value("classpath:policyFile.pdf")
    Resource documentFile;

    public RagDocumentLoader(VectorStore vectorStore) {
        this.vectorStore = vectorStore;
    }

    /**
     * Loads the PDF document, splits it into chunks, and adds them to the vector store for retrieval.
     */
    @PostConstruct
    public void loadPDF() {
        TikaDocumentReader tikaDocumentReader = new TikaDocumentReader(documentFile);
        List<Document> docs = tikaDocumentReader.get();
        TextSplitter textSplitter =
                TokenTextSplitter.builder().withChunkSize(200).withMaxNumChunks(400).build();
        vectorStore.add(textSplitter.split(docs));
    }
}
