package Mini_Survival_Game;

import Mini_Survival_Game.world.chunk.Chunk;
import Mini_Survival_Game.world.chunk.ChunkManager;
import Mini_Survival_Game.world.tile.Tile;
import Mini_Survival_Game.world.tile.tiles.Tiles;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.utils.ScreenUtils;

import java.util.HashMap;
import java.util.Map;

public class Renderer {
    public static final float TILE_SIZE = 24f;
    private static final float MOB_SIZE = 16f;

    private static final long WORLD_SEED = 12345L;      // TODO: temporary field

    // Interpolation factor [0.0, 1.0] representing progress between the previous and next logic tick
    public static float alpha = 0f;

    private static Texture pixel;
    private static TextureAtlas atlas;
    private static final Map<Integer, TextureRegion> tileTextures = new HashMap<>();

    // Initializes renderer's textures into atlas
    public static void init() {
        atlas = new TextureAtlas(Gdx.files.internal("textures.atlas"));
        loadTileTexture(0, "tiles/grass");
    }

    private static void loadTileTexture(int tileId, String regionName) {
        TextureRegion region = atlas.findRegion(regionName);
        if (region == null) {
            throw new IllegalArgumentException("Region not found in atlas: " + regionName);
        }
        tileTextures.put(tileId, region);
    }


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

    private static void renderChunks() {
        for (Chunk chunk : ChunkManager.getLoadedChunks()) {
            renderChunk(chunk);
        }
    }

    private static void renderChunk(Chunk chunk) {
        int baseTileX = chunk.chunkX * ChunkManager.CHUNK_SIZE;
        int baseTileY = chunk.chunkY * ChunkManager.CHUNK_SIZE;

        for (int tx = 0; tx < ChunkManager.CHUNK_SIZE; tx++) {
            for (int ty = 0; ty < ChunkManager.CHUNK_SIZE; ty++) {
                Tile tile = Tiles.get(chunk.tiles[tx][ty]);
                if (tile == null) continue;

                renderTile(tile, baseTileX + tx, baseTileY + ty);
            }
        }
    }

    private static void renderTile(Tile tile, int tileX, int tileY) {
        TextureRegion region = tileTextures.get(tile.id);
        if (region == null) return;

        float worldX = tileX * TILE_SIZE;
        float worldY = tileY * TILE_SIZE;

        GameManager.batch.draw(region, worldX, worldY, TILE_SIZE, TILE_SIZE);
    }


    private static void renderPlayer(float renderX, float renderY) {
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


    public static void render() {
        ScreenUtils.clear(Color.DARK_GRAY);

        float playerRenderX = GameManager.player.getPrevX() + (GameManager.player.getX() - GameManager.player.getPrevX()) * alpha;
        float playerRenderY = GameManager.player.getPrevY() + (GameManager.player.getY() - GameManager.player.getPrevY()) * alpha;

        // GameManager.camera.position.set(playerRenderX, playerRenderY, 0);
        // GameManager.camera.update();

        GameManager.batch.setProjectionMatrix(GameManager.camera.combined);
        GameManager.batch.begin();

        renderChunks();
        renderPlayer(playerRenderX, playerRenderY);

        GameManager.batch.end();
    }

    public static void dispose() {
        if (pixel != null) {
            pixel.dispose();
            pixel = null;
        }
        if (atlas != null) {
            atlas.dispose();
            atlas = null;
        }
        tileTextures.clear();
    }
}