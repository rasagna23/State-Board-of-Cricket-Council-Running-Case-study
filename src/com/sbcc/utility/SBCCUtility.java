package com.sbcc.utility;

import com.sbcc.model.Player;

public class SBCCUtility {

    public Player parsePlayerDetails(String playerDetails) {

        String[] data = playerDetails.split(":");

        String playerId = data[0];
        if(!validatePlayerId(playerId)) {
        	return null;
        }
        String playerName = data[1];
        int matchesPlayed = Integer.parseInt(data[2]);

        // Extract runs scored
        String[] runs = new String[matchesPlayed];
        for (int i = 0; i < matchesPlayed; i++) {
            runs[i] = data[3 + i];
        }

        Player player = new Player();
        int totalRuns = player.calculateTotalRuns(runs);

        String playingZone = data[3 + matchesPlayed];

        // Create Player object using constructor
        player = new Player(playerId, playerName, matchesPlayed, totalRuns, playingZone);

        return player;
    }
    public boolean  validatePlayerId( String playerId) {
    	if(playerId == null) {
    		return false;
    	}
    		return playerId.matches("^[A-Z]{4}[0-9]{4}[A-Z]$");
    	}
    }

