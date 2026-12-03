package ENG102Project;

import java.util.ArrayList;
import java.util.Objects;

public class Inventory {
    private final ArrayList<Item> items = new ArrayList<>();
    private double currentWeight = 0.0;
    private final double maxWeight;
    private final GameCharacter owner;

    /**
     * Inventory class for GameCharacters to store their items in
     * @param owner GameCharacter who possesses this inventory
     */
    public Inventory(GameCharacter owner){
        this.maxWeight = 25.0;
        this.owner = owner;
    }

    /**
     * Checks if the Room has an Item from the String name
     * @param n String value for the name of the Item
     * @return Boolean of whether the Item exists in the items ArrayList by name
     */
    public boolean hasItem(String n){
        for(Item i : items){
            if(i.getName().equalsIgnoreCase(n)){
                return true;
            }
        }
        return false;
    }

    /**
     * Checks if the inventory contains a Key with a doorString matching a Door's name; Returns a boolean accordingly
     * @param d Door you are checking for
     * @return Boolean indicating if the Key is in the inventory
     */
    public boolean hasKeyForDoor(Door d){
        for(Item i : items){
            if(i.getClass() == Key.class){
                if(((Key) i).unlocksDoor(d)){
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * Getter for the index of an Item in the Invetory's ArrayList. This is for accessing that data outside the class to the GameCharacter may use it
     * @param i Item object to be searched for
     * @return int Index of the Item in the ArrayList
     */
    public int getIdxOf(Item i){
        return items.indexOf(i);
    }

    /**
     * Returns and Item object with the same name as input String. Use in tandem with hasItem()
     * @param n name String to check
     * @return Item found in items ArrayList
     */
    public Item getItemFromName(String n){
        for(Item i : items){
            if(i.getName().equalsIgnoreCase(n)){
                return i;
            }
        }
        throw new IllegalArgumentException();
    }

    /**
     * Adds an Item Object to the ArrayList storing items, updates the weight value, and updates the Item on its position
     * @param i Item to be picked up
     * @return Boolean, for success of pick-up
     */
    public boolean addItem(Item i){
        // Returns boolean based on whether item was added to inventory and adds it if it can
        if((currentWeight + i.getWeight() > maxWeight) || !i.isCarryable() || !Objects.equals(owner.getRoom(), i.getRoom()) || i.isHidden()){
            return false;
        } else {
            items.add(i);
            currentWeight += i.getWeight();
            i.pickedUp(owner);
            return true;
        }
    }

    /**
     * Drops the item and places it into the current room
     * @param idx Index of the item being dropped in the inventory
     * @return Boolean value indicating whether or not the item was successfully dropped
     */
    public boolean dropItem(int idx){
        if (idx >= 0 && idx < items.size()) {
            Item item = items.get(idx);
            items.remove(idx);
            item.dropInCurrentRoom();
            currentWeight -= item.getWeight();
            return true;
        } else {
            return false;
        }
    }

    @Override
    public String toString(){
        StringBuilder output = new StringBuilder("\nInventory(" + currentWeight + "/" + maxWeight + "): ");
        for(Item i : items){
            output.append("\n").append(i.toString());
        }
        output.append("\n");
        return output.toString();
    }
}
