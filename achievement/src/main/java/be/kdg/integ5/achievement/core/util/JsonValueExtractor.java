package be.kdg.integ5.achievement.core.util;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

public class JsonValueExtractor {
    public static void extractWinAndPoints() {

        String jsonString = "{\"win\": 1, \"points\": 50, \"gamesPlayed\": 5}";

        try {
            ObjectMapper mapper = new ObjectMapper();
            JsonNode rootNode = mapper.readTree(jsonString);

            int win = rootNode.get("win").asInt();
            int points = rootNode.get("points").asInt();

            System.out.println("Extracted Win: " + win);
            System.out.println("Extracted Points: " + points);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}