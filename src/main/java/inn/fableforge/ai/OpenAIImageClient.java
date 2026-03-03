package inn.fableforge.web;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;

public class OpenAIImageClient {

    private static final String OPENAI_IMAGE_API_URL = "https://api.openai.com/v1/images/generations";
    private final String apiKey;
    private final HttpClient httpClient;
    private final ObjectMapper objectMapper;

    public OpenAIImageClient(String apiKey) {
        this.apiKey = apiKey;
        this.httpClient = HttpClient.newBuilder()
                .connectTimeout(Duration.ofSeconds(30)) // Image generation can take longer
                .build();
        this.objectMapper = new ObjectMapper();
    }

    public String generateImage(String prompt) throws IOException, InterruptedException {
        // Create the JSON payload
        ObjectNode requestBody = objectMapper.createObjectNode();
        requestBody.put("model", "dall-e-3"); // Or dall-e-2 depending on your preference/access
        requestBody.put("prompt", prompt);
        requestBody.put("n", 1);
        requestBody.put("size", "1024x1024");

        String jsonBody = objectMapper.writeValueAsString(requestBody);

        // Build the HTTP request
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(OPENAI_IMAGE_API_URL))
                .header("Content-Type", "application/json")
                .header("Authorization", "Bearer " + apiKey)
                .POST(HttpRequest.BodyPublishers.ofString(jsonBody))
                .build();

        // Send the request
        HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() == 200) {
            // Parse the response
            JsonNode rootNode = objectMapper.readTree(response.body());
            JsonNode dataNode = rootNode.path("data");
            if (dataNode.isArray() && dataNode.size() > 0) {
                JsonNode imageNode = dataNode.get(0);
                return imageNode.path("url").asText();
            }
            return "Error: Unexpected response format from OpenAI.";
        } else {
            return "Error: OpenAI API returned status code " + response.statusCode() + "\n" + response.body();
        }
    }
}
