package Mini_Survival_Game;

public class Updater {
    public static final int TPS = 20; // ticks per second
    public static float gamespeed = 1f;

    public static int tickCount = 0; // ticks since beginning of the day
    public static int gameTime = 0;  // total ticks played

    private Updater() {}

    public static void tick() {
        if (GameManager.paused) return;

        tickCount++;
        gameTime++;


        // player update, very important
        if (GameManager.player != null) {
            GameManager.player.tick();
        }
    }
}