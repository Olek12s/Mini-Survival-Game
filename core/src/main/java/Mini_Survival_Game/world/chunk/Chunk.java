package Mini_Survival_Game.world.chunk;

import java.util.Arrays;

public class Chunk {
    public final int chunkX, chunkY;
    public final int[][] tiles = new int[ChunkManager.CHUNK_SIZE][ChunkManager.CHUNK_SIZE];

    protected Chunk(int chunkX, int chunkY) {
        this.chunkX = chunkX;
        this.chunkY = chunkY;

        for (int[] row : tiles) {
            Arrays.fill(row, -1);
        }
    }
}