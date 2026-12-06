package Prog;
public class Main
{

    public static void main(String[] args)
    {

        Program appLibrary[] = {
                new Tool("Calculator", 8),
                new Game("Tetris", 45, Game.Genre.PUZZLE),
                new Tool("Notepad", 8),
                new Game("Sudoku", 8, Game.Genre.PUZZLE),
                new OnlineGame("Minecraft", 512, 5, Game.Genre.ADVENTURE),
                new OnlineGame("Fortnite", 2048, 100, Game.Genre.ACTION),
        };

        for (Program p : appLibrary)
        {
            p.install();
            if (p instanceof OnlineGame){
                p.run();
                continue;
            } else if (p instanceof Game){
                p.run();
                continue;
            }
            p.run();
        }
    }
}