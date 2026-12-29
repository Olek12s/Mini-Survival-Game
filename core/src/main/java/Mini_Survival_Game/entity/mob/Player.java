package Mini_Survival_Game.entity.mob;

import Mini_Survival_Game.Tickable;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;

public class Player implements Tickable {
    private float x, y;
    private float prevX, prevY;
    private float moveSpeed = 2f;


    public float getX() { return x; }
    public float getY() { return y; }
    public float getPrevX() { return prevX; }
    public float getPrevY() { return prevY; }

    public Player(float startX, float startY) {
        this.x = startX;
        this.y = startY;
        this.prevX = startX;
        this.prevY = startY;
    }

    @Override
    public void tick() {
        prevX = x;
        prevY = y;


        float dx = 0;
        float dy = 0;

        if (Gdx.input.isKeyPressed(Input.Keys.W) || Gdx.input.isKeyPressed(Input.Keys.UP)) dy += 1;
        if (Gdx.input.isKeyPressed(Input.Keys.S) || Gdx.input.isKeyPressed(Input.Keys.DOWN)) dy -= 1;
        if (Gdx.input.isKeyPressed(Input.Keys.A) || Gdx.input.isKeyPressed(Input.Keys.LEFT)) dx -= 1;
        if (Gdx.input.isKeyPressed(Input.Keys.D) || Gdx.input.isKeyPressed(Input.Keys.RIGHT)) dx += 1;

        if (dx != 0 && dy != 0) {
            float invSqrt2 = 0.70710677f;
            dx *= invSqrt2;
            dy *= invSqrt2;
        }

        x += dx * moveSpeed;
        y += dy * moveSpeed;
    }
}