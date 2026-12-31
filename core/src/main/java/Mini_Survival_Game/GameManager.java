package Mini_Survival_Game;

import Mini_Survival_Game.entity.mob.Player;
import Mini_Survival_Game.utilities.FontManager;
import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.InputAdapter;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public class GameManager extends Game {
    public static SpriteBatch batch;
    public static OrthographicCamera camera;
    public static Player player;

    public static boolean paused = false;

    @Override
    public void create() {
        batch = new SpriteBatch();
        camera = new OrthographicCamera();
        player = new Player(0, 0);

        Renderer.init();
        setScreen(new GameScreen());
        Gdx.input.setInputProcessor(new InputHandler());}

    @Override
    public void render() {
        super.render();
    }

    @Override
    public void resize(int width, int height) {
        super.resize(width, height);
    }

    @Override
    public void dispose() {
        super.dispose();
        if (batch != null) batch.dispose();
        FontManager.dispose();
        Renderer.dispose();
    }
}