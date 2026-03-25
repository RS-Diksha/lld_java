import java.util.Deque;

public class Game {

    Board board;
    Deque<Player> playerList;
    Dice d;
    String winner;

    Game()
    {
        initialiseGame();
    }
    public void initialiseGame(){
        board=new Board(10,2,4);
        d=new Dice(1);
        addPlayers();
    }

    public void addPlayers()
    {
        Player p1 =new Player("player1",0);
        Player p2 =new Player("player2",0);
        playerList.add(p1);
        playerList.add(p2);

    }

    public void startGame()
    {
        while(winner== null)
        {
            Player p=playerList.pop();

        }
    }



}
