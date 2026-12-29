package Mini_Survival_Game;

import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.utils.viewport.ExtendViewport;

public class GameScreen extends ScreenAdapter {
    private static final float MAX_FRAME_TIME = 0.25f;

    private final ExtendViewport viewport;
    private float accumulator = 0f;

    public GameScreen() {
        viewport = new ExtendViewport(20 * 24, 11.25f * 24, GameManager.camera);
    }

    @Override
    public void render(float delta) {
        float step = 1f / (Updater.TPS * Updater.gamespeed);
        accumulator += Math.min(delta, MAX_FRAME_TIME);

        while (accumulator >= step) {
            Updater.tick();
            accumulator -= step;
        }

        Renderer.alpha = accumulator / step;
        Renderer.render();

        Renderer.render();
    }

    @Override
    public void resize(int width, int height) {
        viewport.update(width, height);
    }
}