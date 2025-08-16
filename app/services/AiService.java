package services;

import com.fasterxml.jackson.databind.JsonNode;

public interface AiService {
    
    public JsonNode sendMessage(String message);

}
