package Mini_Survival_Game;

import com.badlogic.gdx.Input;
import com.badlogic.gdx.InputAdapter;

public class InputHandler extends InputAdapter {
    public static boolean up, down, left, right;
    public static boolean W, A, S, D;

    @Override
    public boolean keyDown(int keycode) {
        if (keycode == Input.Keys.UP) up = true;
        if (keycode == Input.Keys.DOWN) {
            down = true;
            System.out.println("DOWN: " + keycode + " | W=" + W + " A=" + A + " S=" + S + " D=" + D);
        }
        if (keycode == Input.Keys.LEFT) left = true;
        if (keycode == Input.Keys.RIGHT) right = true;

        if (keycode == Input.Keys.W) W = true;
        if (keycode == Input.Keys.A) A = true;
        if (keycode == Input.Keys.S) S = true;
        if (keycode == Input.Keys.D) D = true;
        return true;
    }

    @Override
    public boolean keyUp(int keycode) {
        if (keycode == Input.Keys.UP) up = false;
        if (keycode == Input.Keys.DOWN) down = false;
        if (keycode == Input.Keys.LEFT) left = false;
        if (keycode == Input.Keys.RIGHT) right = false;

        if (keycode == Input.Keys.W) W = false;
        if (keycode == Input.Keys.A) A = false;
        if (keycode == Input.Keys.S) S = false;
        if (keycode == Input.Keys.D) D = false;
        return true;
    }
}