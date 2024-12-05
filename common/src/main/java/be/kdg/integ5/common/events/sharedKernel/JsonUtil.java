package be.kdg.integ5.common.events.sharedKernel;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.util.*;

public class JsonUtil {

    private static final ObjectMapper objectMapper = new ObjectMapper();

    public static List<Map<String, Object>> extractCriteria(String criteriaJson) throws Exception {
        List<Map<String, Object>> criteriaList = new ArrayList<>();

        JsonNode rootNode = objectMapper.readTree(criteriaJson);


        if (rootNode.has("criteria") && rootNode.get("criteria").isArray()) {
            JsonNode criteriaArray = rootNode.get("criteria");


            for (JsonNode criterionNode : criteriaArray) {
                if (criterionNode.isObject()) {
                    Map<String, Object> criterionMap = new HashMap<>();


                    if (criterionNode.has("key")) {
                        criterionMap.put("key", criterionNode.get("key").asText());
                    }
                    if (criterionNode.has("operator")) {
                        criterionMap.put("operator", criterionNode.get("operator").asText());
                    }
                    if (criterionNode.has("value")) {
                        JsonNode valueNode = criterionNode.get("value");
                        Object value;

                        if (valueNode.isTextual()) {
                            value = valueNode.asText();
                        } else if (valueNode.isNumber()) {
                            value = valueNode.numberValue();
                        } else if (valueNode.isBoolean()) {
                            value = valueNode.asBoolean();
                        } else {
                            value = valueNode.toString(); // For any other type
                        }
                        criterionMap.put("value", value);
                    }

                    criteriaList.add(criterionMap);
                }
            }
        } else {
            throw new IllegalArgumentException("Input criteria JSON must contain a 'criteria' array.");
        }

        return criteriaList;
    }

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
