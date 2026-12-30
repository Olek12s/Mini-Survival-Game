package Mini_Survival_Game.entity.mob;

import Mini_Survival_Game.InputHandler;
import Mini_Survival_Game.Tickable;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;

public class Player extends Mob implements Tickable {
    public Player(float x, float y) {
        super(x, y);
    }

    @Override
    public void tick() {
        prevX = x; prevY = y;

        // player movement
        float dx = 0; float dy = 0;

        if (dx != 0 || dy != 0) {
            System.out.println("TICK dx=" + dx + " dy=" + dy + " | x=" + x + " y=" + y);
        }

        if (InputHandler.up || InputHandler.W) dy += 1;
        if (InputHandler.down || InputHandler.S) dy -= 1;
        if (InputHandler.left || InputHandler.A) dx -= 1;
        if (InputHandler.right || InputHandler.D) dx += 1;

        // movement on diagonal
        if (dx != 0 && dy != 0) {
            float len = (float) Math.sqrt(dx * dx + dy * dy);
            dx /= len;
            dy /= len;
        }

        x += dx * moveSpeed;
        y += dy * moveSpeed;
    }
}