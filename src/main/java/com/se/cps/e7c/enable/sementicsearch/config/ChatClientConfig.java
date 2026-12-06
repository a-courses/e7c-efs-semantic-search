package com.se.cps.e7c.enable.sementicsearch.config;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.ai.chat.client.advisor.api.Advisor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ChatClientConfig {

    @Bean
    public ChatClient chatClientSupportRag(ChatClient.Builder chatClientBuilder) {
        return chatClientBuilder.defaultSystem("""
                        You are a helpful assistant that provides support for the E7C application. Please answer the user's question in a clear and concise manner.
                        """)
                .defaultUser(""" 
                        How can you help me with the E7C application?
                        """)
                .build();
    }

    @Bean
    public ChatClient chatClientPDFRag(ChatClient.Builder chatClientBuilder) {
        Advisor loggerAdvisor = new SimpleLoggerAdvisor();
        return chatClientBuilder.defaultAdvisors(loggerAdvisor)
                .build();
    }
}
