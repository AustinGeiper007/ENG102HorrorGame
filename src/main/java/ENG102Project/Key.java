package ENG102Project;

import java.util.ArrayList;

public class Key extends Item{
    private final ArrayList<String> doorStrings = new ArrayList<>();

    /**
     * Subclass of Item. Used to unlock doors
     * @param name String representing name of the Key as seen by the player
     * @param description String representing description of the Key as seen by the player
     * @param doorString String representing the Door it should unlock (must match Doors name exactly)
     * @param weight Double representing the weight of the Key in the player inventory
     * @param hidden Boolean indicating whether the key needs to be inspected to be found
     */
    // Old version for Keys with only 1 door
    public Key(String name, String description, String doorString, double weight, boolean hidden){
        super(name, description, weight, true, hidden);
        doorStrings.add(doorString);
    }

    // New version for keys with multiple doors (use keyhole tag to assign doors)
    public Key(String name, String description, double weight, boolean hidden){
        super(name, description, weight, true, hidden);
    }

    public ArrayList<String> addDoorString(String ds){
        doorStrings.add(ds);
        return doorStrings;
    }

    public boolean unlocksDoor(Door d){
        for(String ds : doorStrings){
            if(ds.equalsIgnoreCase(d.getName())){
                return true;
            }
        }
        return false;
    }

    @Override
    public String toString(){
        StringBuilder str = new StringBuilder(super.toString() + "\n      Unlocks: ");
        for(String ds : doorStrings){
            str.append(ds).append(", ");
        }
        str = new StringBuilder(str.substring(0, str.length() - 2));
        return str.toString();
    }
}
