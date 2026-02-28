import java.util.ArrayList;
import java.util.List;

public class PlayerGameStatistics {

    private Game game;
    private Player player;
    private int fieldGoals;
    private int threePoints;
    private int freeThrows;
    private int offensiveRebounds;
    private int defensiveRebounds;
    private int assists;

    public PlayerGameStatistics(Game game, Player player, int fieldGoals, int threePoints, int freeThrows,
                                int offensiveRebounds, int defensiveRebounds, int assists) {
        this.game = game;
        this.player = player;
        this.fieldGoals = fieldGoals;
        this.threePoints = threePoints;
        this.freeThrows = freeThrows;
        this.offensiveRebounds = offensiveRebounds;
        this.defensiveRebounds = defensiveRebounds;
        this.assists = assists;
    }

    public static List<PlayerGameStatistics> populatePlayerGameStats(Game game, List<Player> players, int[][] stats){
        List<PlayerGameStatistics> playerGameStats = new ArrayList<>();
        for(int i = 0; i < players.size(); i++){
            Player player = players.get(i);
            int[] stat = stats[i];
            PlayerGameStatistics playerGameStat = new PlayerGameStatistics(
                    game,
                    player,
                    stat[0],
                    stat[1],
                    stat[2],
                    stat[3],
                    stat[4],
                    stat[5]
            );
            playerGameStats.add(playerGameStat);
        }
        return playerGameStats;
    }

    public int getPlayerGameScore(){
        return fieldGoals * 2 + freeThrows + threePoints;
    }

    public Game getGame() {
        return game;
    }

    public void setGame(Game game) {
        this.game = game;
    }

    public Player getPlayer() {
        return player;
    }

    public void setPlayer(Player player) {
        this.player = player;
    }

    public int getFieldGoals() {
        return fieldGoals;
    }

    public void setFieldGoals(int fieldGoals) {
        this.fieldGoals = fieldGoals;
    }

    public int getThreePoints() {
        return threePoints;
    }

    public void setThreePoints(int threePoints) {
        this.threePoints = threePoints;
    }

    public int getFreeThrows() {
        return freeThrows;
    }

    public void setFreeThrows(int freeThrows) {
        this.freeThrows = freeThrows;
    }

    public int getOffensiveRebounds() {
        return offensiveRebounds;
    }

    public void setOffensiveRebounds(int offensiveRebounds) {
        this.offensiveRebounds = offensiveRebounds;
    }

    public int getDefensiveRebounds() {
        return defensiveRebounds;
    }

    public void setDefensiveRebounds(int defensiveRebounds) {
        this.defensiveRebounds = defensiveRebounds;
    }

    public int getAssists() {
        return assists;
    }

    public void setAssists(int assists) {
        this.assists = assists;
    }
}
