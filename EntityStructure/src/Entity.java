
public class Entity {

	protected String type;
	protected int tileX;     
	protected int tileY;    
	protected String facing; 
	protected String name;
	protected float speed;
	protected boolean isCrouching;
	protected boolean isSprinting;
	     
	public Entity(int tileX, int tileY, String facing) {
		 this.tileX = tileX;
	     this.tileY = tileY;
	     this.facing = facing;
    }
	 public int getTileX() { return tileX; }
	 public int getTileY() { return tileY; }

    public void setTilePosition(int x, int y) {
        this.tileX = x;
        this.tileY = y;
    }

    public String getFacing() { return facing; }
    public void setFacing(String facing) { this.facing = facing; }

    public float getSpeed() { return speed; }
    public void setSpeed(float speed) { this.speed = speed; }

    public boolean isCrouching() { return isCrouching; }
    public void setCrouching(boolean crouch) { isCrouching = crouch; }

    public boolean isSprinting() { return isSprinting; }
    public void setSprinting(boolean sprint) { isSprinting = sprint; }
}

