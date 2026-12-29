package Mini_Survival_Game;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.utils.ScreenUtils;

public class Renderer {
    private static Texture pixel;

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
        float size = 16f;
        GameManager.batch.setColor(Color.GREEN);
        GameManager.batch.draw(
                getPixel(),
                GameManager.player.getX() - size / 2f,
                GameManager.player.getY() - size / 2f,
                size,
                size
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