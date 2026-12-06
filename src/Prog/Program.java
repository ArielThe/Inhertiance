package Prog;
class Program
{
    private String name;
    private int size;

    public Program(String name, int size)
    {
        this.name = name;
        this.size = size;
    }

    public String getName()
    {
        return name;
    }

    public Boolean setName(String name)
    {
        if (name.isBlank()) return false;
        this.name = name;
        return true;
    }

    public int getSize() {
        return size;
    }

    public Boolean setSize(int size) {
        if (size < 0) return false;
        this.size = size;
        return true;
    }

    public void install()
    {
        System.out.printf("Installing %s\n", this.getName());
    }

    public void run()
    {
        System.out.printf("\nRunning %s\n", this.getName());
    }

}

class Tool extends Program
{

    public Tool(String name, int size)
    {
        super(name, size);
    }
    @Override
    public void run()
    {
        System.out.printf("\nRunning %s\n", this.getName());
    }
}

class Game extends Program
{
    public enum Genre {
        ACTION, STRATEGY, SPORTS, PUZZLE, ADVENTURE
    }

    private Genre genre;

    public Genre getGenre() {
        return genre;
    }

    public void setGenre(Genre genre) {
        this.genre = genre;
    }

    public Game(String name, int size, Genre genre)
    {
        super(name, size);
        this.genre = genre;
    }

    public void play()
    {
        System.out.printf("\nPlaying %s\n", this.getName());
    }

    @Override
    public void run()
    {
        System.out.printf("\nRunning %s\nPlaying %s\n", this.getName(), this.getName());
    }
}

class OnlineGame extends Game
{
    private int players;

    public int getPlayers() {
        return players;
    }

    public void setPlayers(int players) {
        this.players = players;
    }

    public OnlineGame(String name, int size, int players, Genre genre)
    {
        super(name, size, genre);
        this.players = players;
    }

    public void connect()
    {
        System.out.printf("\nConnecting %s to server\n", this.getName());
    }
    @Override
    public void run()
    {
        System.out.printf("\nRunning %s\nConnecting %s to server\nPlaying %s\n", this.getName(), this.getName(), this.getName());
    }
    @Override
    public void play()
    {
        System.out.printf("\nConnecting %s to server\nPlaying %s\n",this.getName() , this.getName());
    }
}
