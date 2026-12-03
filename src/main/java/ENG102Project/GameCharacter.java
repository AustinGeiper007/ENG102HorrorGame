package ENG102Project;

public abstract class GameCharacter implements Inspectable {
    protected String name;
    protected final String description;
    protected Room room;
    protected Inventory inventory = new Inventory(this);
    protected boolean inspected = false;
    protected double susTracker = 0;

    /**
     * Constructor for the abstract GameCharacter class
     * @param name Name of the GameCharacter as seen by the player
     * @param description Description of the GameCharacter as seen by the player
     */
    public GameCharacter(String name, String description){
        this.name = name;
        this.description = description;
    }

    /**
     * Assigns a given room to the GameCharacter
     * @param room Room to be assigned to
     */
    public void setRoom(Room room){
        this.room = room;
    }

    /**
     * Getter for the current room of the GameCharacter
     * @return Room object the GameCharacter is in
     */
    public Room getRoom(){
        return room;
    }

    /**
     * Getter for the name of the GameCharacter
     * @return String value representing the name of the character
     */
    public String getName(){
        return name;
    }

    /**
     * Primary function to move between rooms
     * @param direction Character indicating the direction the GameCharacter will be moving
     * @return Boolean Value indicating success of function
     */
    public boolean moveRoom(char direction){
        Room oldRoom  = room;
        if(room.getDoor(direction) == null || room.getDoor(direction).isLocked()){
            return false;
        }
        Room newRoom = room.getDoor(direction).getOtherSide(room);
        if(newRoom == null){
            return false;
        } else {
            oldRoom.removeCharacter(this);
            newRoom.addCharacter(this);
            return true;
        }
    }

    public boolean goToRoom(Room r){
        if (r != null) {
            room.removeCharacter(this);
            r.addCharacter(this);
            return true;
        } else {
            return false;
        }
    }

    /**
     * Function for a GameCharacter to pick up a specific item and have it added to their inventory. More details in Inventory class
     * @param i Item object to be picked up
     * @return Boolean from the Inventory addItem() (based on whether the pick-up was successful)
     */
    public boolean pickUpItem(Item i){
        return inventory.addItem(i);
    }

    /**
     * Function for a GameCharacter to drop a specified Item from their inventory
     * @param i Item object to be dropped
     * @return Boolean from the Inventory dropItem() (based on whether the pick-up was successful)
     */
    public boolean drop(Item i){
        int idx = inventory.getIdxOf(i);
        return inventory.dropItem(idx);
    }

    /**
     * Function for characters outside the GameCharacter and subclasses to be able to call on the inventory hasItem(). Primarily for testing purposes
     * @param n String representing the name of the item looking for to be passed to the inventory's hasItem()
     * @return boolean indicating whether the item exists in the inventory of the character
     */
    public boolean hasItem(String n){
        return inventory.hasItem(n);
    }

    /**
     * Gets the inventory toString so the GameCharacter can view it
     * @return String value listing the inventory's contents
     */
    public String inventoryString(){
        return inventory.toString();
    }

    @Override
    public String inspectString() {
        return toString();
    }

    @Override
    public boolean wasInspected(){
        return inspected;
    }

    @Override
    public boolean inspect(){
        inspected = true;
        susTracker++;
        double chance = susTracker * 0.2;
        System.out.println(inspectString());
        return Math.random() <= chance;
    }

    @Override
    public String toString() {
        String str = name + ": " + description;
        if(inspected){
            str += inventory.toString();
        }
        return str;
    }
}
