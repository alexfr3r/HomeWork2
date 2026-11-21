package practiceStatic;

public class GameSettings {
    // поля
    static int maxPlayers;
    final String gameName;
    int currentPlayers;

    // конструктор
    GameSettings (String gameName, int currentPlayers) {
        this.gameName = gameName;
        this.currentPlayers = currentPlayers;
    }

    public static void setMaxPlayers(int newMaxPlayers) {
        GameSettings.maxPlayers = newMaxPlayers;
    }

    public void addPlayer() {
        currentPlayers++;
    }

    public void printGameStatus() {
        System.out.println(this.gameName + currentPlayers + " " + GameSettings.maxPlayers);
    }
}
