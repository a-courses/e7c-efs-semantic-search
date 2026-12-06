package com.se.cps.e7c.enable.sementicsearch.config;

import jakarta.annotation.PostConstruct;
import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class DataLoaderComponent {

    private final VectorStore vectorStore;

    public DataLoaderComponent(VectorStore vectorStore) {
        IO.println("--------------DataLoaderComponent initialized.------------------------");
        this.vectorStore = vectorStore;
        IO.println("--------------DataLoaderComponent completed.------------------------");
    }

    @PostConstruct
    public void loadData() {
        IO.println("--------------Data load init to the vector store.------------------------");
        List<String> dataStrings = List.of(
                "The quick brown fox jumps over the lazy dog.",
                "A journey of a thousand miles begins with a single step.",
                "To be or not to be, that is the question.",
                "All that glitters is not gold.",
                "I think, therefore I am."
        );
        List<Document> collectDocuments = dataStrings.stream().map(Document::new).collect(Collectors.toList());
        this.vectorStore.add(collectDocuments);
        IO.println("--------------Data loaded into the vector store.------------------------");
    }
}
