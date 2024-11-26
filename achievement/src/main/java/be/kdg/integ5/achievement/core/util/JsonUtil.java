package be.kdg.integ5.achievement.core.util;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class JsonUtil {
    
    private static final ObjectMapper objectMapper = new ObjectMapper();

    public static Map<String, Object> extractKeyValuePairs(String jsonString) throws Exception {

        Map<String, Object> keyValueMap = new HashMap<>();
        JsonNode rootNode = objectMapper.readTree(jsonString);

        if (rootNode.isObject()) {
            Iterator<Map.Entry<String, JsonNode>> fields = rootNode.fields();
            while (fields.hasNext()) {
                Map.Entry<String, JsonNode> field = fields.next();
                keyValueMap.put(field.getKey(), field.getValue().asText());
            }
        } else {
            throw new IllegalArgumentException("Input JSON must be an object.");
        }
        return keyValueMap;
    }
}