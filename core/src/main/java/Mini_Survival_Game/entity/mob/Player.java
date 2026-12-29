package Mini_Survival_Game.entity.mob;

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
        if (Gdx.input.isKeyPressed(Input.Keys.W) || Gdx.input.isKeyPressed(Input.Keys.UP)) dy += 1;
        if (Gdx.input.isKeyPressed(Input.Keys.S) || Gdx.input.isKeyPressed(Input.Keys.DOWN)) dy -= 1;
        if (Gdx.input.isKeyPressed(Input.Keys.A) || Gdx.input.isKeyPressed(Input.Keys.LEFT)) dx -= 1;
        if (Gdx.input.isKeyPressed(Input.Keys.D) || Gdx.input.isKeyPressed(Input.Keys.RIGHT)) dx += 1;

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