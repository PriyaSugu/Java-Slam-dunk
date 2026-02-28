import  java.util.List;
import java.util.ArrayList;

public class Player {
    private String name;
    private int number;

    public Player(String name, int number){
        this.name = name;
        this.number  = number;
    }

    public static List<Player> populatePlayers(String[][] playerData, int team){
        List<Player> players = new ArrayList<>();
        for(String[] data: playerData){
            int teamId = Integer.parseInt(data[0]);
            if(teamId == team) {
                String name = data[1];
                int number = Integer.parseInt(data[2]);
                players.add(new Player(name, number));
            }
        }
        return players;
    }

    public void printPlayer(){
        System.out.println("Player Name:" +this.name+ ", Player Number: "+ this.number);
    }

    public String getName() {
        return this.name;
    }
}
