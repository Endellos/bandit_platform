package be.kdg.integ5.lobby.domain;

import org.slf4j.Logger;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class MatchmakingQueue {

    Logger logger = org.slf4j.LoggerFactory.getLogger(MatchmakingQueue.class);
    // Step 1: Create a private static variable for the Singleton instance
    private static MatchmakingQueue instance;

    // Step 2: Use a Map to store gameId -> playerId

    private final Map<UUID, UUID> queue;

    // Step 3: Private constructor to prevent instantiation from other classes
    private MatchmakingQueue() {
        this.queue = new HashMap<>();
    }

    // Step 4: Public method to provide access to the Singleton instance
    public static synchronized MatchmakingQueue getInstance() {
        if (instance == null) {
            instance = new MatchmakingQueue(); // Lazy initialization
        }
        return instance;
    }

    // Step 5: Method to add a player to the queue for a specific gameId
    public MatchingResult addPlayerToQueue(UUID playerId, UUID gameId) {
        // Check if a player is already waiting for the gameId
        if (queue.containsKey(gameId)) {

            // Found a match, proceed with matchmaking logic
            UUID firstPlayer = queue.get(gameId);


            // Remove both players from the queue after matching
            queue.remove(gameId);
            logger.info("Match found between " + firstPlayer + " and " + playerId);

            return new MatchingResult(gameId, firstPlayer, playerId);

        }

        // Add the player to the queue for the gameId
        queue.put(gameId, playerId);
        return null;

    }

    // Step 6: Method to remove a player from the queue
    public boolean removePlayerFromQueue(UUID playerId) {
        return queue.entrySet().removeIf(entry -> entry.getValue().equals(playerId));
    }

    // Step 7: Check if a player is waiting for a specific gameId
    public boolean isPlayerWaiting(UUID gameId) {
        return queue.containsKey(gameId);
    }


    // Getter for testing purposes (to view the current queue)
    public Map<UUID, UUID> getQueue() {
        return queue;
    }
}
