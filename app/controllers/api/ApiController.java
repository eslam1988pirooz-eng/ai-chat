package controllers.api;

import play.mvc.*;
import play.libs.ws.*;
import services.AiService;
import services.DeepSeekAiService;
import play.libs.Json;
import com.fasterxml.jackson.databind.JsonNode;

public class ApiController extends Controller { 

    private final WSClient ws;
    private final AiService service;

    @Inject
    public ApiController(WSClient ws, AiService service) {
        this.ws = ws;
        this.service = service;
    }

    public Result sendMessage(Http.Request request) {
        JsonNode body = request.body().asJson();
        JsonNode response = service.sendMessage(body);

        return ok(response)
            .as("application/json; charset=utf-8");
    }

}
