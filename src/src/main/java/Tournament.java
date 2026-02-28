import java.util.*;

public class Tournament {
    private String name;
    private  String season;
    private List<Team> teams;
    private List<Game> games;
    private Player mostValuablePlayer;

    public Tournament(String season, String name) {
        this.season = season;
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSeason() {
        return season;
    }

    public void setSeason(String season) {
        this.season = season;
    }

    public List<Team> getTeams() {
        return teams;
    }

    public void setTeams(List<Team> teams) {
        this.teams = teams;
    }

    public List<Game> getGames() {
        return games;
    }

    public void setGames(List<Game> games) {
        this.games = games;
    }

    public Player getMostValuablePlayer() {
        return mostValuablePlayer;
    }

    public void setMostValuablePlayer(Player mostValuablePlayer) {
        this.mostValuablePlayer = mostValuablePlayer;
    }

    public Player highestScorer(List<Game> games) {
        Map<Player, Integer> playerScores = getPlayerIntegerMap(games);

        // Find the player with the highest score
        Player hScorer = null;
        int highestScore = Integer.MIN_VALUE;
        for (Map.Entry<Player, Integer> entry : playerScores.entrySet()) {
            int value = entry.getValue();
            if (value > highestScore) {
                highestScore = value;
                hScorer = entry.getKey();
            }
        }
        setMostValuablePlayer(hScorer);
        return hScorer;
    }

    private static Map<Player, Integer> getPlayerIntegerMap(List<Game> games) {
        Map<Player, Integer> playerScores = new HashMap<>();

        // Aggregate scores for all players
        for (Game game : games) {
            for (PlayerGameStatistics stats : game.getPlayerGameStatistics()) {
                Player player = stats.getPlayer();
                int playerScore = stats.getPlayerGameScore();

                if (playerScores.containsKey(player)) {
                    playerScore += playerScores.get(player);
                }
                playerScores.put(player, playerScore);
            }
        }
        return playerScores;
    }

    // Method to get MVP stats
    public Map<String, String> mvpStats(ArrayList<Game> games) {
        Map<String, String> stats = new LinkedHashMap<>();
        int totalGamesPlayed = 0;
        int totalPointsScored = 0;
        int totalRebounds = 0;
        int totalAssists = 0;
        String playerName = "";

        for (Game game : games) {
            for (PlayerGameStatistics gameStats : game.getPlayerGameStatistics()) {
                Player player = gameStats.getPlayer();
                if (player.equals(mostValuablePlayer)) {
                    totalGamesPlayed++;
                    int points = gameStats.getPlayerGameScore();
                    totalPointsScored += points;
                    int oRebounds = gameStats.getOffensiveRebounds();
                    int dRebounds = gameStats.getDefensiveRebounds();
                    totalRebounds += oRebounds + dRebounds;
                    totalAssists += gameStats.getAssists();
                    playerName = player.getName();
                }
            }
        }

        System.out.println("-------------------------------------------------------");
        stats.put("MVP Player", playerName);
        stats.put("Total Rebounds", String.valueOf(totalRebounds));
        stats.put("Total Assists", String.valueOf(totalAssists));
        stats.put("Total Games Played", String.valueOf(totalGamesPlayed));
        stats.put("Total Points Scored", String.valueOf(totalPointsScored));

        return stats;
    }

    // Method to get tournament winner team
    public Team getTournamentWinner() {
        // Create a map to count wins for each team
        Map<Team, Integer> teamWins = new HashMap<>();

        // Iterate over games to count wins
        for (Game game : games) {
            Team winningTeam = game.getWinningTeam();
            if (winningTeam != null) {
                teamWins.put(winningTeam, teamWins.getOrDefault(winningTeam, 0) + 1);
            }
        }

        // Find the team with the most wins
        Team potentialWinner = null;
        int maxWins = 0;
        boolean draw = false;

        for (Map.Entry<Team, Integer> entry : teamWins.entrySet()) {
            if (entry.getValue() > maxWins) {
                maxWins = entry.getValue();
                potentialWinner = entry.getKey();
                draw = false; // reset the draw flag
            } else if (entry.getValue() == maxWins) {
                draw = true; // if multiple teams have the same maxWins
            }
        }

        // If there's a draw, no clear winner, return null or some indication of a draw
        if (draw) {
            return null; // Represents a draw
        }

        return potentialWinner; // Returns the team with the most wins if no draw
    }
}
