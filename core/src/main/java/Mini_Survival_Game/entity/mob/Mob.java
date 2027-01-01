package Mini_Survival_Game.entity.mob;

public abstract class Mob {
    protected float x, y;
    protected float prevX, prevY;
    protected float moveSpeed = 3f;

    public float getX() { return x; }
    public float getY() { return y; }
    public float getPrevX() { return prevX; }
    public float getPrevY() { return prevY; }


    protected Mob(float x, float y) {
        this.x = x; this.y = y;
        prevX = x; prevY = y;
    }
}
