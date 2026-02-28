import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Game {
    private int gameNumber;
    private String date;
    private Team homeTeam;
    private Team awayTeam;
    private int attendance;
    private List<PlayerGameStatistics> playerGameStatistics;
    int homeTeamScore;
    int awayTeamScore;
    Team winner;

    public Game(int gameNumber, String date, Team homeTeam, Team awayTeam, int attendance) {
        this.gameNumber = gameNumber;
        this.date = date;
        this.homeTeam = homeTeam;
        this.awayTeam = awayTeam;
        this.attendance = attendance;
        this.playerGameStatistics = new ArrayList<>();
    }

    public static List<Game> populateGame(List<Team> teams, String[][] gameData){
        List<Game> games = new ArrayList<>();
        for(String[] data: gameData){
            int gameNumber = Integer.parseInt(data[0]);
            String date = data[1];
            Team homeTeam = teams.get(Integer.parseInt(data[2]));
            Team awayTeam = teams.get(Integer.parseInt(data[3]));
            int attendance = Integer.parseInt(data[4]);
            games.add(new Game(gameNumber,date,homeTeam,awayTeam,attendance));
        }
        return games;
    }

    public void printGameDetails(){
        System.out.println("Game #" + gameNumber);
        System.out.println("Date: " + date);
        System.out.println("Attendance: " + attendance);

        System.out.print("Home Team:");
        Team.printTeamData(homeTeam);

        System.out.print("Away Team:");
        Team.printTeamData(awayTeam);
    }

    public int getGameNumber() {
        return gameNumber;
    }

    public void setGameNumber(int gameNumber) {
        this.gameNumber = gameNumber;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public Team getAwayTeam() {
        return awayTeam;
    }

    public void setAwayTeam(Team awayTeam) {
        this.awayTeam = awayTeam;
    }

    public Team getHomeTeam() {
        return homeTeam;
    }

    public void setHomeTeam(Team homeTeam) {
        this.homeTeam = homeTeam;
    }

    public int getAttendance() {
        return attendance;
    }

    public void setAttendance(int attendance) {
        this.attendance = attendance;
    }

    public void addPlayerGameStats(PlayerGameStatistics stats) {
        playerGameStatistics.add(stats);
    }

    public List<PlayerGameStatistics> getPlayerGameStatistics(){
        return playerGameStatistics;
    }

    public void getTeamScore(){
        homeTeamScore = calculateTeamScore(homeTeam);
        awayTeamScore = calculateTeamScore(awayTeam);
        if (homeTeamScore > awayTeamScore) {
            System.out.println("Team " + homeTeam.getName() + " score: " + homeTeamScore);
            System.out.println("Team " + awayTeam.getName() + " score: " + awayTeamScore);
        } else {
            System.out.println("Team " + awayTeam.getName() + " score: " + awayTeamScore);
            System.out.println("Team " + homeTeam.getName() + " score: " + homeTeamScore);
        }
    }

    private int calculateTeamScore(Team team) {
        int teamScore = 0;
        for(PlayerGameStatistics statistics: playerGameStatistics){
            Player player = statistics.getPlayer();
            if(team.hasPlayer(player)){
                teamScore += statistics.getPlayerGameScore();
            }
        }
        return teamScore;
    }

    public String gameSummary() {
        getTeamScore();
        if (homeTeamScore > awayTeamScore) {
            winner = homeTeam;
            return homeTeam.getName() + " wins against " +
                    awayTeam.getName() + " with a score of " +
                    homeTeamScore + " - " + awayTeamScore;
        } else if (homeTeamScore < awayTeamScore) {
            winner = awayTeam;
            return awayTeam.getName() + " wins against " +
                    homeTeam.getName() + " with a score of " +
                    awayTeamScore + " - " + homeTeamScore;
        } else {
            winner = null;
            return "The game between " + homeTeam.getName() +
                    " and " + awayTeam.getName() +
                    " ended in a draw with a score of " +
                    homeTeamScore + " - " + awayTeamScore;
        }
    }

    // Function to get highest team scorer
    public Player highestTeamScorer(Team team) {
        Player highestScorer = null;
        int highestScore = Integer.MIN_VALUE;
        for (PlayerGameStatistics stats : playerGameStatistics) {
            Player player = stats.getPlayer();
            if (team.hasPlayer(player)) {
                int playerScore = stats.getPlayerGameScore();
                if (playerScore > highestScore) {
                    highestScore = playerScore;
                    highestScorer = player;
                }
            }
        }
        return highestScorer;
    }

    // Helper function to get highest scrorers in a game
    public Map<Team, Player> highestScorer() {
        Map<Team, Player> highestScorers = new HashMap<>();

        Player homeTeamScorer = highestTeamScorer(homeTeam);
        Player awayTeamScorer = highestTeamScorer(awayTeam);

        highestScorers.put(homeTeam, homeTeamScorer);
        highestScorers.put(awayTeam, awayTeamScorer);

        return highestScorers;
    }

    public Team getWinningTeam() {
        if (homeTeamScore > awayTeamScore) {
            return homeTeam;
        } else if (awayTeamScore > homeTeamScore) {
            return awayTeam;
        } else {
            return null; // Draw
        }
    }
}
