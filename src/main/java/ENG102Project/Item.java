package ENG102Project;

import java.util.ArrayList;

public class Item implements Inspectable {
    protected final String name;
    protected final String description;

    protected final double weight;
    protected final boolean carryable;
    protected boolean hidden;
    protected boolean inspected; // Can probably be merged with the above varible in some way but I am too lazy to do all of that work

    protected Room room;
    protected Item superItem;
    protected ArrayList<Item> subItems = new ArrayList<>();
    protected GameCharacter holder = null;

    /**
     * Item constructor. Used to represent various objects found through the map
     * @param name Name of the Item as seen by the player
     * @param description Description of the Item as seen by the player
     * @param weight Weight value of the Item as used by the Inventory class
     * @param carryable Boolean value for whether the Item can be picked up, regardless of weight
     * @param hidden Boolean value for whether the Item can be seen without using an inspect command
     */
    public Item(String name, String description, double weight, boolean carryable, boolean hidden){
        this.name = name;
        this.description = description;
        this.weight = weight;
        this.carryable = carryable;
        this.hidden = hidden;
    }

    /**
     * Assigns a given room to the Item and its subItems
     * @param r Room to be assigned
     */
    public void setRoom(Room r){
        this.room = r;
        for(Item i : subItems){
            i.setRoom(r);
        }
    }

    /**
     * Removes the Item and its subItems room values. Primarily used when being picked up
     */
    public void exitRoom(){
        if (room != null) {
            room.removeItem(this);
        }
        for(Item i : subItems){
            i.exitRoom();
        }
    }

    /**
     * Adds a given subItem to the Item, assigns the subItems superItem, and updates the subItems room
     * @param i Item to be added to the subItems ArrayList
     */
    public void addSubItem(Item i){
        subItems.add(i);
        i.assignSuperItem(this);
        i.setRoom(this.room);
    }

    /**
     * Removes a given subItem from the subItems ArrayList and prompts the subItem to update accordingly
     * @param i Item to be removed
     */
    public void removeSubItem(Item i){
        subItems.remove(i);
        i.exitSuperItem();
    }

    /**
     * Assigns a given superItem to the Item running the command
     * @param i Item to be assigned to the superItem position
     */
    public void assignSuperItem(Item i){
        superItem = i;
    }

    /**
     * Removes the superItem reference value
     */
    public void exitSuperItem(){
        superItem = null;
    }

    /**
     * Getter for Item's name
     * @return String value for name of the Item as seen by the player
     */
    public String getName(){
        return name;
    }

    /**
     * Getter for the Item's weight
     * @return Double for the Items weight value
     */
    public double getWeight(){
        return weight;
    }

    /**
     * Getter for the Item's room
     * @return Room from the items Room reference
     */
    public Room getRoom(){
        return room;
    }

    /**
     * Getter for an items superItem
     * @return Item object of the superItem
     */
    public Item getSuperItem(){
        return superItem;
    }

    /**
     * Checks if somewhere in the subItems ArrayList, exists an Item with the given name
     * @param n String value of the name to be searched for
     * @return A boolean indicating whether the name provided matches a subItem in the Item
     */
    public boolean hasSubItem(String n){
        for (Item item : subItems) {
            if (item.findItem(n) != null) {
                return true;
            }
        }

        return false;
    }

    /**
     * Finds this Item or one of its descendants by name.
     * @param n name to search for
     * @return matching Item, or null if no match exists in this subtree
     */
    public Item findItem(String n) {
        if (name.equalsIgnoreCase(n)) {
            return this;
        }

        for (Item item : subItems) {
            Item found = item.findItem(n);
            if (found != null) {
                return found;
            }
        }

        return null;
    }

    /**
     * Getter for carryable value
     * @return Boolean representing if the item can be carried
     */
    public boolean isCarryable(){
        return carryable;
    }

    /**
     * Getter for the hidden value
     * @return Boolean representing if the item is hidden and needs to be inpected to find
     */
    public boolean isHidden() {
        return hidden;
    }

    /**
     * Getter for the GameCharacter holding the item
     * @return GameCharacter representing who is holding the Item
     */
    public GameCharacter getHolder(){
        return holder;
    }

    /**
     * Method used to inform an Item it's been picked up and update accordingly
     * @param holder GameCharacter picking up the item
     */
    public void pickedUp(GameCharacter holder){
        // Use method when picked up
        /* Checklist
         * + Removed from its superItem
         * + Remove reference to superItem
         * + Removed from its room
         * + Remove reference to the room
         * + Assigned its holder
         * ~ Holder picks it up/adds to inventory
         * (^ Done in the inventory class not here)
         */
        if(superItem != null){
            superItem.removeSubItem(this);
        }
        exitRoom();
        this.holder = holder;

    }

    /**
     * Adds the Item to the Room the holder is in, and removes it from the holders inventory. Updates subItems accordingly aswell
     */
    public void dropInCurrentRoom(){
        Room room  = holder.getRoom();
        room.addItem(this);
        holder = null;
        for(Item i : subItems){
            i.setRoom(room);
            i.holder = null;
        }
    }

    @Override
    public String inspectString() {
        StringBuilder str;
        if(!subItems.isEmpty()){
            str = new StringBuilder("You found something!");
            str.append("\n      Sub-Items: ");
            for(Item i: subItems){
                if(!i.isHidden()){
                    str.append("\n      ").append(i);
                }
            }
            str.append("\n");
        } else {
            str = new StringBuilder("Theres nothing special about this object");
        }
        return str.toString();
    }

    @Override
    public boolean inspect(){
        inspected = true;
        hidden = false;
        for(Item i : subItems){
            i.hidden = false;
        }
        System.out.println(inspectString());
        return false; // Pretty much useless, only here for a return type so other classes can have it
    }

    @Override
    public boolean wasInspected(){
        return inspected;
    }

    @Override
    public String toString(){
        StringBuilder returner = new StringBuilder("+ " + name + ": " + description + "\n      Weight: " + weight + "\n      Can be carried: " + carryable);
        if(!subItems.isEmpty() && inspected){
            returner.append("\n      Sub-Items: ");
            for(Item i: subItems){
                if(!i.isHidden()){
                    returner.append("\n      ").append(i);
                }
            }
        }
        return returner.toString();
    }
}
