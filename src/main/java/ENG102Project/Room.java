package ENG102Project;

import java.util.ArrayList;

public class Room implements Inspectable{
    private final ArrayList<GameCharacter> gameCharacters = new ArrayList<>();
    private final ArrayList<Item> items = new ArrayList<>();

    private final String name;
    private final String description;
    private boolean inspected = false;

    private Door nDoor;
    private Door eDoor;
    private Door sDoor;
    private Door wDoor;

    /**
     * Room object representing different areas of the map. Linked by doors
     * @param name String representing the name of the Room as seen by the player
     * @param description String representing the description of the Room as seen by the player
     */
    public Room(String name, String description){
        this.name=name;
        this.description=description;
    }

    /**
     * Adds a given GameCharacter to the gameCharacters ArrayList for the room, and updates said GameCharacter
     * @param c Character to be added to the Room
     */
    public void addCharacter(GameCharacter c){
        gameCharacters.add(c);
        c.setRoom(this);
    }

    /**
     * Removes a provided GameCharacter from the rooms gameCharacter ArrayList, and sets the GameCharacters new room accordingly
     * @param c GameCharacter to be removed
     */
    public void removeCharacter(GameCharacter c){
        gameCharacters.remove(c);
        c.setRoom(null);
    }

    /**
     * Checks if a GameCharacter is in the room based on a String representing the name
     * @param n String value representing a match to the name of the GameCharacter you are searching for
     * @return A boolean value representing whether the GameCharacter is in the room
     */
    public boolean hasCharacter(String n){
        for(GameCharacter gc : gameCharacters){
            if(gc.getName().equalsIgnoreCase(n)){
                return true;
            }
        }
        return false;
    }

    /**
     * Adds a given Item to the items ArrayList for the Room, and updates the item accordingly
     * @param i Item to be added to the Room
     */
    public void addItem(Item i){
        items.add(i);
        i.setRoom(this);
    }

    /**
     * Removes a given Item from the Room and updates the item accordingly
     * @param i Item to be removed from the room
     */
    public void removeItem(Item i){
        items.remove(i);
        i.setRoom(null);
    }

    /**
     * Checks if the Room has an Item from the String name
     * @param n String value for the name of the Item
     * @return Boolean of whether the Item exists in the items ArrayList by name
     */
    public boolean hasItem(String n){
        for (Item item : items) {
            if (item.findItem(n) != null) {
                return true;
            }
        }
        return false;
    }

    /**
     * Returns an Item object with the same name as input String. Use in tandem with hasItem()
     * @param n name String to check
     * @return Item found in items ArrayList
     */
    public Item getItemFromName(String n){
        for (Item item : items) {
            Item found = item.findItem(n);
            if (found != null) {
                return found;
            }
        }
        throw new IllegalArgumentException("No item named: " + n);
    }

    /**
     * Returns a GameCharacter object with a name matching that of the input. Use in tandem with hasCharacter()
     * @param n name String to check
     * @return GameCharacter found in gameCharacters ArrayList
     */
    public GameCharacter getCharacterFromName(String n){
        for(GameCharacter gc : gameCharacters){
            if(gc.getName().equalsIgnoreCase(n)){
                return gc;
            }
        }
        throw new IllegalArgumentException();
    }

    /**
     * Checks if the room has a door by a given name
     * @param n Name of the door being searched for as a String
     * @return A boolean indicating whether there is a door with a matching name in the room
     */
    public boolean hasDoor(String n){
        return (nDoor != null && n.equalsIgnoreCase(nDoor.getName())) || (eDoor != null && n.equalsIgnoreCase(eDoor.getName())) || (sDoor != null && n.equalsIgnoreCase(sDoor.getName())) || (wDoor != null && n.equalsIgnoreCase(wDoor.getName()));
    }

    /**
     * Getter for a Door for an inputted String value of its name
     * @param n String value representing the Door's name
     * @return Door with a matching name, or null if none exists in this room
     */
    public Door getDoorFromName(String n){
        if(nDoor != null && n.equalsIgnoreCase(nDoor.getName())){
            return nDoor;
        } else if(eDoor != null && n.equalsIgnoreCase(eDoor.getName())){
            return eDoor;
        } else if(sDoor != null && n.equalsIgnoreCase(sDoor.getName())){
            return sDoor;
        }else if(wDoor != null && n.equalsIgnoreCase(wDoor.getName())){
            return wDoor;
        } else {
            return null;
        }
    }

    /**
     * Sets a given Door object to one of the 4 available slots in the room
     * @param d Door to be assigned to the room
     * @param direction Directional slot the Door is to be placed in
     */
    public void setDoor(Door d, char direction){
        if(direction == 'n'){
            nDoor = d;
            d.setRoom(this);
        } else if(direction == 'e'){
            eDoor = d;
            d.setRoom(this);
        } else if(direction == 's'){
            sDoor = d;
            d.setRoom(this);
        } else if(direction == 'w'){
            wDoor = d;
            d.setRoom(this);
        } else {
            throw new IllegalArgumentException();
        }
    }

    /**
     * Gets the door at a specified position
     * @param d direction of the door, represented by a character with a cardinal direction
     * @return Door object for door in a specified direction (including null if empty)
     */
    public Door getDoor(char d){
        return switch (d) {
            case 'n', 'N' -> nDoor;
            case 'e', 'E' -> eDoor;
            case 's', 'S' -> sDoor;
            case 'w', 'W' -> wDoor;
            default -> throw new IllegalArgumentException();
        };
    }

    /**
     * Getter for the name of the door
     * @return String of the name value for the door
     */
    public String getName(){
        return name;
    }

    @Override
    public String toString(){
        StringBuilder returner = new StringBuilder(name.toUpperCase() + ": " + description + "\nOccupants: \n");
        for(GameCharacter c : gameCharacters){
            returner.append("   ").append(c.toString()).append("\n");
        }
        returner.append("Items: \n");
        for(Item i : items){
            if(!i.hidden){
                returner.append("   ").append(i.toString()).append("\n");
            }
        }
        returner.append("Doors: \n");
        if(nDoor != null){
            returner.append("   North: ").append(nDoor).append("\n");
        }
        if(eDoor != null){
            returner.append("   East: ").append(eDoor).append("\n");
        }
        if (sDoor != null) {
            returner.append("   South: ").append(sDoor).append("\n");
        }
        if (wDoor != null) {
            returner.append("   West: ").append(wDoor).append("\n");
        }
        return returner.toString();
    }

    @Override
    public String inspectString() {
        return "";
    }

    @Override
    public boolean inspect() {
        inspected = true;
        boolean foundAThing = false;
        for(Item i : items){
            if(i.isHidden()){
                foundAThing = true;
            }
            i.hidden = false;
        }
        if(foundAThing){
            System.out.println("You found something new!");
            System.out.println(this);
        } else {
            System.out.println("You did not find anything new in this room\n");
        }
        return false;
    }

    @Override
    public boolean wasInspected() {
        return inspected;
    }
}
