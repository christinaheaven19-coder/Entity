import java.util.*;

public class Guard extends Entity{

	private Tile currentSoundSource;

    protected int fovRange; //field of view range
    protected boolean active;
	 protected PatrolRoute patrolRoute;
	 protected GuardType guardType;
	 protected Tile[][] grid;
	    

	 private static final float SPEED_REGULAR = 1.0f;
	 private static final float SPEED_RECT = 1.5f;
	 private static final float SPEED_NARROW = 2.0f;
	 
	 
	 public Guard(int tileX, int tileY, String facing, GuardType type, Tile[][] grid, PatrolRoute patrolRoute) {

    
    super(tileX, tileY, facing);

    this.guardType = type;
    this.grid = grid;
    this.patrolRoute = patrolRoute;
    this.type = "Guard";
    this.active = true;

    switch (guardType) {
    case REGULAR:
        this.speed = SPEED_REGULAR;
        break;
    case RECTANGULAR:
        this.speed = SPEED_RECT;
        break;
    case NARROW:
        this.speed = SPEED_NARROW;
        break;
    default:
        this.speed = SPEED_REGULAR;
        break;
}
}
	  
	  

	 public boolean Fov(Player player) {

		   
		    int px = player.tileX;
		    int py = player.tileY;

		
		    int gx = this.tileX;
		    int gy = this.tileY;

		    switch (guardType) {

		        case REGULAR:
		           
		            return Math.abs(px - gx) <= 1 && Math.abs(py - gy) <= 1;

		        case RECTANGULAR:
		            return isInFront(px, py, gx, gy, 3, 1);

		        case NARROW:
		            return isInFront(px, py, gx, gy, 4, 0);
		    }

		    return false;
		}


	
	    private boolean isInFront(int px, int py, int gx, int gy, int length, int halfWidth) {

	        String dir = this.facing;  

	        if ("N".equals(dir)) {
	            return px >= gx - halfWidth && px <= gx + halfWidth &&
	                   py < gy && py >= gy - length;
	        }

	        if ("S".equals(dir)) {
	            return px >= gx - halfWidth && px <= gx + halfWidth &&
	                   py > gy && py <= gy + length;
	        }

	        if ("E".equals(dir)) {
	            return py >= gy - halfWidth && py <= gy + halfWidth &&
	                   px > gx && px <= gx + length;
	        }

	        if ("W".equals(dir)) {
	            return py >= gy - halfWidth && py <= gy + halfWidth &&
	                   px < gx && px >= gx - length;
	        }

	        return false;
	    }


	    public boolean detectSound(Tile soundSource, int radius) {

	        if (soundSource == null) return false;

	       
	        int dist = soundSource.manhattanDistance(
	        		new Tile(tileX, tileY, null, false)

	        );

	        if (dist <= radius) {
	            currentSoundSource = soundSource;
	            return true;
	        }

	        return false;
	    }


	    public boolean reactToThrownItem(Tile itemTile, Item thrown) {
	        return detectSound(itemTile, thrown.getSoundRadius());
	    }

	    public boolean getActive() { return active; }
	    public void setActive(boolean active) { this.active = active; }

	    
	}
