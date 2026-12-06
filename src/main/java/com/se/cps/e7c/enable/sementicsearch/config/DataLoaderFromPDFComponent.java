package com.se.cps.e7c.enable.sementicsearch.config;

import jakarta.annotation.PostConstruct;
import org.springframework.ai.document.Document;
import org.springframework.ai.reader.tika.TikaDocumentReader;
import org.springframework.ai.transformer.splitter.TokenTextSplitter;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class DataLoaderFromPDFComponent {

    private final VectorStore vectorStore;

    @Value("classpath:Overseas_Travel_Policy_2024.pdf")
    Resource resourcePdf;

    public DataLoaderFromPDFComponent(VectorStore vectorStore) {
        this.vectorStore = vectorStore;
    }

    @PostConstruct
    public void loadDataFromPDF() {
        IO.println("--------------Data load from PDF init to the vector store.------------------------");

        TikaDocumentReader tikaDocumentReader = new TikaDocumentReader(resourcePdf);
        List<Document> documents = tikaDocumentReader.get();

        TokenTextSplitter splitter = TokenTextSplitter.builder()
                .withChunkSize(800)
                .build();
        List<Document> chunks = splitter.apply(documents);

        this.vectorStore.add(chunks);

        IO.println("--------------Data loaded from PDF into the vector store.------------------------");
    }

}
