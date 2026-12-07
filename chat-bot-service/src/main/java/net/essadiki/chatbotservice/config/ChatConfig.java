package net.essadiki.chatbotservice.config;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ChatConfig {

    @Bean
    public ChatClient chatClient(
            ChatClient.Builder builder,
            ToolCallbackProvider toolCallbackProvider) {

        return builder
                .defaultSystem("""
                        Tu es un assistant bancaire.
                        Utilise les outils MCP disponibles
                        pour consulter les beneficiaires
                        et les virements.
                        N'invente aucune donnee bancaire.
                        Reponds dans la langue de l'utilisateur.
                        Tu peux uniquement consulter les donnees.
                        """)
                .defaultToolCallbacks(toolCallbackProvider)
                .build();
    }
}