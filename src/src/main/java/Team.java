import java.util.ArrayList;
import java.util.List;

public class Team {
    private String name;
    private String conference;
    private List<Player> players;

    public Team(String name, String conference){
        this.name = name;
        this.conference = conference;
        players = new ArrayList<>();
    }

    public String getName(){
        return this.name;
    }

    public String getConference(){
        return this.conference;
    }

    public List<Player> getPlayers(){
        return this.players;
    }

    public void addPlayer(Player player){
        players.add(player);
    }


    public static void printTeamData(Team team){
        System.out.println(" " + team.name + " Conference: "+ team.conference);
        System.out.println("----------------------------------------------------");
        for(Player player: team.getPlayers()){
            player.printPlayer();
        }
    }

    public boolean hasPlayer(Player player) {
        return players.contains(player);
    }
}
