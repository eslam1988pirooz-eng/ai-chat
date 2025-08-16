package services;

import play.mvc.*;
import play.libs.ws.*;
import play.libs.Json;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletionStage;
import com.fasterxml.jackson.databind.JsonNode;

import services.AiService;

public class DeepSeekAiService implements AiService {

    private final WSClient ws;

    public DeepSeekAiService(WSClient ws) {
        this.ws = ws;
    }

    @Override
    public JsonNode sendMessage(List<Map> messages) {
        String apiUrl = "https://api.deepseek.com/v1/chat/completions";

        JsonNode jsonBody = Json.newObject()
                .put("model", "deepseek-chat")
                .put("messages", messages);
                
        JsonNode response = ws.url(apiUrl)
                .setHeader("Authorization", "Bearer your_token")
                .setHeader("Content-Type", "application/json")
                .post(jsonBody);

        return response;

    }

}
