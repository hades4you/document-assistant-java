package com.assistant;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

class AIService {

    // Change IP if Ollama runs on another machine
    private static final String OLLAMA_URL =
            "http://192.168.1.6:11434/api/generate";

    public static String summarize(String text) throws Exception {

        String requestBody = """
        {
          "model": "llama3",
          "prompt": "Summarize the following text:\\n%s",
          "stream": false
        }
        """.formatted(escapeJson(text));

        HttpClient client = HttpClient.newHttpClient();

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(OLLAMA_URL))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(requestBody))
                .build();

        System.out.println("\nConnection Established with LLM Model\n");
        System.out.println("Processing...\n");

        HttpResponse<String> response =
                client.send(request, HttpResponse.BodyHandlers.ofString());
                

        return extractResponse(response.body());
    }

    private static String escapeJson(String text) {
        return text
                .replace("\\", "\\\\")
                .replace("\"", "\\\"")
                .replace("\r", "")
                .replace("\n", "\\n");
    }

    private static String extractResponse(String json) {
        String key = "\"response\":\"";
        int start = json.indexOf(key);

        if (start == -1) {
            return "No response from model";
        }

        start += key.length();
        int end = json.indexOf("\"", start);

        return json.substring(start, end)
                   .replace("\\n", "\n");
    }
}