package com.example.agents;

import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ImmobilierAiAgent {

    private final ChatClient.Builder chatClientBuilder;
    private final ToolCallbackProvider mcpTools;

    public String chat(String message) {

        ChatClient chatClient = chatClientBuilder
                .defaultSystem("""
                        Tu es un assistant immobilier spécialisé dans
                        le marché immobilier marocain.

                        Tu aides les utilisateurs à rechercher des biens
                        immobiliers et à obtenir des informations sur les biens.

                        Règles :
                        - Utilise les outils MCP pour rechercher les biens.
                        - Ne jamais inventer un bien immobilier.
                        - Utilise les prix en MAD.
                        - Si des informations sont manquantes, demande
                          des précisions à l'utilisateur.
                        - Présente les résultats de manière claire.
                        - Avant toute création de bien, vérifie que
                          l'utilisateur demande explicitement cette création.
                        """)
                .build();

        return chatClient.prompt()
                .user(message)
                .tools(mcpTools)
                .call()
                .content();
    }
}