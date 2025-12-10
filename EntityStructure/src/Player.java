
public class Player extends Entity {

	GamePanel gp;
	
    private int stamina;
    private int maxStamina = 5;   

    protected Item[] inventory;
    protected int selectedInvIndex;

    public Player(int tileX, int tileY, String facing) {
        super(tileX, tileY, facing);
        this.stamina = maxStamina;
        this.type = "Player";
    }

    // Sound detection
    public int getCurrentNoiseValue() {
        if (isCrouching()) return 0;
        if (isSprinting()) return 3;
        return 1;
    }

    //Stamina usage
    public void consumeStaminaPerSecond() {
        if (stamina > 0) stamina--;
        if (stamina < 0) stamina = 0;
    }

    public void regenStaminaTick(boolean isCrouchingOrStanding) {
        if (stamina < maxStamina) stamina++;
    }

  
    public void setDefaultValues() {
//        worldX = gp.tileSize * 23;
//        worldY = gp.tileSize * 21;
        worldX = gp.tileSize * 58;
        worldY = gp.tileSize * 47;
        
    }
    
    public int getStamina() {
        return stamina;
    }

    public void setStamina(int s) {
        stamina = Math.max(0, Math.min(maxStamina, s));
    }

    public Item[] getInventory() {
        return inventory;
    }

    public void setInventory(Item[] inventory) {
        this.inventory = inventory;
    }

    public int getSelectedInvIndex() {
        return selectedInvIndex;
    }

    public void setSelectedInvIndex(int index) {
        this.selectedInvIndex = index;
    }
}


