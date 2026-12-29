package Mini_Survival_Game;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.utils.ScreenUtils;

public class Renderer {
    private static Texture pixel;
    private static final float MOB_SIZE = 16f;

    // Interpolation factor [0.0, 1.0] representing progress between the previous and next logic tick
    public static float alpha = 0f;

    public static Texture getPixel() {
        if (pixel == null) {
            Pixmap pixmap = new Pixmap(1, 1, Pixmap.Format.RGBA8888);
            pixmap.setColor(Color.WHITE);
            pixmap.fill();
            pixel = new Texture(pixmap);
            pixmap.dispose();
        }
        return pixel;
    }

    public static void render() {
        ScreenUtils.clear(Color.DARK_GRAY);

//        GameManager.camera.position.set(GameManager.player.getX(), GameManager.player.getY(), 0);
//        GameManager.camera.update();

        GameManager.batch.setProjectionMatrix(GameManager.camera.combined);
        GameManager.batch.begin();

        renderPlayer();

        GameManager.batch.end();
    }

    private static void renderPlayer() {

        // Linearly interpolate (lerp) between previous and current tick positions for smooth rendering
        float renderX = GameManager.player.getPrevX() + (GameManager.player.getX() - GameManager.player.getPrevX()) * alpha;
        float renderY = GameManager.player.getPrevY() + (GameManager.player.getY() - GameManager.player.getPrevY()) * alpha;

        GameManager.batch.setColor(Color.GREEN);
        GameManager.batch.draw(
                getPixel(),
                renderX - MOB_SIZE / 2f,
                renderY - MOB_SIZE / 2f,
                MOB_SIZE,
                MOB_SIZE
        );
        GameManager.batch.setColor(Color.WHITE);
    }

    public static void dispose() {
        if (pixel != null) {
            pixel.dispose();
            pixel = null;
        }
    }
}