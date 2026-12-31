package Mini_Survival_Game.world.chunk;

public class Chunk {
    public final int chunkX, chunkY;
    public final int[][] tiles = new int[ChunkManager.CHUNK_SIZE][ChunkManager.CHUNK_SIZE];

    public Chunk(int chunkX, int chunkY) {
        this.chunkX = chunkX;
        this.chunkY = chunkY;
    }
}