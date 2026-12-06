package com.se.cps.e7c.enable.sementicsearch.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/rag")
public class RagPdfReaderController {

    private final ChatClient chatClient;
    private final VectorStore vectorStore;

    public RagPdfReaderController(@Qualifier("chatClientPDFRag") ChatClient chatClient, VectorStore vectorStore) {
        this.chatClient = chatClient;
        this.vectorStore = vectorStore;
    }

    @GetMapping("/pdf/ask")
    public ResponseEntity<String> askQuestion(String question) {
        // Retrieve relevant documents from the vector store based on the question
        IO.println("--------------Retrieving relevant documents from the PDF vector store.------------------------");
        SearchRequest searchRequest = SearchRequest.builder().query(question).topK(5).similarityThreshold(0.5).build();
        List<Document> searchResultDocument = this.vectorStore.similaritySearch(searchRequest);
        String combinedDocumentText = searchResultDocument.stream().map(Document::getText).collect(Collectors.joining(System.lineSeparator()));

        String content = this.chatClient.prompt()
                .system(promptSystemSpec ->  promptSystemSpec.text("""
                        {retrieved_documents}.
                        """).param("retrieved_documents", combinedDocumentText))
                .user(question).call().content();
        IO.println("--------------Retrieved relevant documents from the PDF vector store.------------------------");
        return ResponseEntity.ok(content);

    }
}
