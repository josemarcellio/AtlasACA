package com.josemarcellio.atlasaca.manager;

import java.util.*;

public class BanManager {

    private final Set<UUID> bannedPlayers; // UUID of players banned through commands
    private final Map<UUID, Map<String, Integer>> vulcanFlaggedPlayers; // UUID of players flagged by Vulcan

    public BanManager() {
        this.bannedPlayers = new HashSet<>();
        this.vulcanFlaggedPlayers = new HashMap<>();
    }

    // Command-based banning
    public void banPlayer(UUID uuid) {
        bannedPlayers.add(uuid);
    }

    public void unbanPlayer(UUID uuid) {
        bannedPlayers.remove(uuid);
    }

    public boolean isPlayerBanned(UUID uuid) {
        return bannedPlayers.contains(uuid);
    }

    // Vulcan flag tracking
    public void addVulcanFlaggedPlayer(UUID uuid, String reason) {
        Map<String, Integer> reasons = vulcanFlaggedPlayers.computeIfAbsent(uuid, k -> new HashMap<>());
        reasons.put(reason, reasons.getOrDefault(reason, 0) + 1);
    }

    public void removeVulcanFlaggedPlayer(UUID uuid) {
        vulcanFlaggedPlayers.remove(uuid);
    }

    public boolean isVulcanFlagged(UUID uuid) {
        return vulcanFlaggedPlayers.containsKey(uuid);
    }

    public String getVulcanFlagReasonsFormatted(UUID uuid) {
        Map<String, Integer> reasons = vulcanFlaggedPlayers.getOrDefault(uuid, new HashMap<>());
        List<String> formattedReasons = new ArrayList<>();
        for (Map.Entry<String, Integer> entry : reasons.entrySet()) {
            String reason = entry.getKey();
            int count = entry.getValue();
            if (count > 1) {
                formattedReasons.add(reason);
                //formattedReasons.add(reason + " (x" + count + ")");
            } else {
                formattedReasons.add(reason);
            }
        }
        return String.join(", ", formattedReasons);
    }
}
