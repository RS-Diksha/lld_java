import java.util.concurrent.ThreadLocalRandom;

public class Board {

    Cell[][] cells;

//    dynamic number of rows and column (boardSize)


    Board(int boardSize,int numberOfSnakes,int numberOfLadders )
    {
        initialiseCells(boardSize);
        addSnakesLadders(cells,numberOfSnakes,numberOfLadders);
    }


    private void initialiseCells(int bs)
    {
        for(int i=0;i<bs;i++)
        {
            for(int j=0;j<bs;j++)
            {
                cells[i][j]= new Cell();
            }
        }
    }

    private void addSnakesLadders(Cell[][]cells,int nS,int nL )
    {
        while(nS>0||nL>0)
        {
            int x= ThreadLocalRandom.current().nextInt(1,cells.length*cells.length+1);
            int y= ThreadLocalRandom.current().nextInt(1,cells.length*cells.length+1);
            if(x>=y && nS==0)
                continue;
            else if(x>y)
                nS--;
            else if( y>=x && nL==0)
                continue;
            else if(y>x)
                nL--;

            Cell c=getCell(x);
            c.jump=new Jump(x,y);

        }
    }

    Cell getCell(int pos)
    {
        int br= pos/cells.length;
        int bc= pos%cells.length;
        return cells[br][bc];
    }

}
