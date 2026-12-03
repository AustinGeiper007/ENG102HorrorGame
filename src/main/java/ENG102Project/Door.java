package ENG102Project;

import java.util.Objects;

public class Door implements Inspectable {
    private final String name;
    private final String description;
    private Room room1;
    private Room room2;
    private boolean locked;
    private boolean inspected;

    /**
     * Door object. Used to connect and move between rooms. Can be locked or unlocked
     * @param name The name of the Door as seen by the player. Used primarily in parsing
     * @param description The description of the door as seen by the player
     * @param locked Boolean value for whether the door is locked and needs a key to open
     */
    public Door(String name, String description, boolean locked){
        this.name = name;
        this.description = description;
        this.locked = locked;
    }

    /**
     * Assigns the given room to 1 of the 2 room instance variables. Assigns to the first open one
     * @param r Room to be assigned
     */
    public void setRoom(Room r){
        if(room1==null){
            room1 = r;
        } else if(room2==null){
            room2 = r;
        } else {
            throw new IllegalStateException();
        }
    }

    /**
     * Takes a Room object, and returns whichever it isn't, to funcitonally get the other side of the door
     * @param current Used for Room on the current side of the door
     * @return Room object on the opposite side of the input room object
     */
    public Room getOtherSide(Room current){
        if(Objects.equals(current, room1)){
            return room2;
        } else if(Objects.equals(current, room2)){
            return room1;
        } else {
            throw new IllegalArgumentException();
        }
    }

    /**
     * Unlocks the door.
     */
    public void unlock(){
        locked = false;
    }

    /**
     * Locks the door.
     */
    public void lock(){
        locked = true;
    }

    /**
     * Toggles the locked status of the door
     */
    public void toggleLock(){
        if(locked){
            unlock();
        }else{
            lock();
        }
    }

    /**
     * Getter for the doors name. Used for checking if doors match
     * @return A String value for the doors name
     */
    public String getName(){
        return name;
    }

    /**
     * Getter for whether or not the door is locked
     * @return A boolean value indicating whether or not the door is locked
     */
    public boolean isLocked(){
        return locked;
    }

    /**
     * Getter for the inspected instance variable
     * @return A boolean value representing whether or not the Door has been inspected by the user
     */
    @Override
    public boolean wasInspected(){
        return inspected;
    }

    /**
     * Sets inspection status to true and prints out data about the door
     * @return false, used by other classes to represent getting caught, player cannot be caught inspecting a door, so it will always return false
     */
    @Override
    public boolean inspect(){
        inspected = true;
        System.out.println(inspectString());
        return false;
    }

    /**
     * Makes and returns a String expressing information to be accessed after inspection
     * @return String value of inspected info
     */
    @Override
    public String inspectString() {
        return "This door links " + room1.getName() + " and " + room2.getName();
    }

    /**
     * Makes and returns a String of all player accessible info of the Door
     * @return String of info for player
     */
    @Override
    public String toString(){
        String str = name;
        if(locked){
            str += " [LOCKED";
        } else {
            str += " [UNLOCKED";
        }
        if(inspected){
            str += "; Links: " + room1.getName() + " and " + room2.getName();
        }
        str += "]";
        if(description != null){
            str += ": " + description;
        }
        return str;
    }
}
