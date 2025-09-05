package com.shubhgupta.practise.mainfiles;

import java.util.*;

public class Leaderboard {

    // Data structure to store player winnings
    // TODO: choose an appropriate Map or other structure
    // Example: private final Map<Long, Double> playerWins;
    private Map<Long, Double> playerWins;

    public Leaderboard(Map<Long, Double> playerWins) {
        // TODO: initialize your data structure
        this.playerWins = playerWins;
    }

    /**
     * Records a win for the given player.
     *
     * @param playerId The unique player ID.
     * @param amount   The win amount (credits).
     *                 Only positive amounts should be added.
     */
    public void recordWin(long playerId, double amount) {
        // TODO: implement logic to update the total winnings
        List<Map.Entry<Long, Double>> playerEntryWins = new ArrayList<>(this.playerWins.entrySet());
        for(Map.Entry<Long, Double> e : playerEntryWins){
            if(e.getKey()==playerId){
                e.setValue(e.getValue()+amount);
            }
        }
    }

    /**
     * Returns the top N players by total winnings.
     * The result should be sorted by total winnings (descending),
     * and may be represented as a list of entries: (playerId, totalWin).
     *
     * @param n The number of top players to return.
     * @return List of playerId → totalWin entries, sorted by winnings.
     */
    public List<Map.Entry<Long, Double>> getTopPlayers(int n) {
        // TODO: implement sorting and return the top N
        List<Map.Entry<Long, Double>> playerEntryWins = new ArrayList<>(this.playerWins.entrySet());
        return playerEntryWins.stream().sorted((e1,e2)->e1.getValue().compareTo(e2.getValue())).limit(Long.parseLong(""+n)).toList();
//        return playerEntryWins.stream().limit(n);
    }

    // Optional: helper method for resetting or clearing the leaderboard
    public void reset() {
        // TODO: implement reset logic if needed
//        List<Map.Entry<Long, Double>> playerEntryWins = new ArrayList<>(this.playerWins.entrySet());
//        for(Map.Entry<Long, Double> e : playerEntryWins){
//            e.setValue(null);
//        }
        this.playerWins = new HashMap<Long, Double>();
    }

    // Optional: main method for quick manual testing
    public static void main(String[] args) {
        Leaderboard lb = new Leaderboard(new HashMap<Long, Double>());

        // Example usage:
        lb.recordWin(1L, 100);
        lb.recordWin(2L, 250);
        lb.recordWin(1L, 50);

        List<Map.Entry<Long, Double>> topPlayers = lb.getTopPlayers(2);
        // TODO: print results for testing
    }
}
