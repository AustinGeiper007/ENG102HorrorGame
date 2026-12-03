package ENG102Project;

import java.util.Scanner;

public class Player extends GameCharacter {

    private boolean playing = true;
    private boolean debugging = false;
    private Room start;
    private final int healthMax = 5;
    private int health = healthMax;

    // Primarily for admin access and cheats, not used in typical gameplay
    private DungeonParser parser;
    private boolean cheating = false;
    private boolean hasMKey = false;

    //<editor-fold desc="Long strings">
    String helpStr = """
                1. help - outputs menu containing full command list that you can use
                2. look - get a description of the room you are in and its contents
                3-6. north/east/south/west - Go through the door in that direction to the next room
                7. inspect:[itemname/doorname/charactername/"room"] - input one of the following to see the details about that item, door or character
                8/9. lock:[doorname]/unlock:[doorname] - locks and unlocks given doors respectively
                10. pickup:[itemname] - pick up the item
                11. drop:[itemname] - drop the item in the room you are in
                12. inventory - prints out your inventory information
                13. exit - quit the game
                -1. ???
                """;
    String cheatHelpStr = """
            -1. cheatson - Enables use of cheat codes
            -2. mkey - Gives you a master key to unlock any door in the dungeon
            -3. goto:[roomname] - Teleports you to another room in the dungeon
            """;
    String faultyCmdStr = "Command not recognized: please try again. (Use \"help\" or \"1\" to view command list)\n";
    String missingArgStr = "The command you are tyring to use requires an argument, which seems to be missing.\nPlease try again...\n";
    //</editor-fold>

    public Player(String name, String description){
        super(name,description);
    }

    private void win(){
        playing = false;
        System.out.println("\nYou win! You escaped the dungeon");
    }

    private void lose(){
        playing = false;
        System.out.println("\nYou have lost");
    }

    private void caught(){
        room.removeCharacter(this);
        start.addCharacter(this);
        health--;
        if(health <= 0){
            lose();
        }
        System.out.println("You got caught looking around and being where you shouldn't, so you have returned to the cell");
    }

    public void playCommand(String cmd, String argument){
        // For testing purposes
        if (debugging) {
            System.out.println("Diagnostic Data: -------------------");
            System.out.println("    + Command: (" + cmd + ")");
            System.out.println("    + Argument: (" + argument + ")");
            System.out.println("------------------------------------\n");
        }

        // MAIN SWITCH OF DOOM
        /* Needs:
         * + help
         * + look
         * + north
         * + east
         * + south
         * + west
         * - inspect (god help us all)
         * + door locking/unlocking
         * + pickup
         * + drop
         * + inventory
         * + exit
         * + catch-all
         */

        switch (cmd){
            case "goto", "-3" -> {
                if (cheating) {
                    if(argument.isBlank()){
                        System.out.println(missingArgStr);
                    } else {
                        goToCheat(argument);
                    }
                } else {
                    System.out.println(faultyCmdStr);
                }
            }
            case "mkey", "-2" -> {
                if (cheating) {
                    getMKeyCheat();
                } else {
                    System.out.println(faultyCmdStr);
                }
            }
            case "cheatson", "-1" -> {
                cheating = true;
                System.out.println("[CHEATS ON]");
            }
            case "debug", "0" -> enableDebugMode();
            case "help", "1" -> printHelpStr();
            case "look", "2" -> printRoomStr();
            case "north", "n", "3" -> moveNorthCommand();
            case "east", "e", "4" -> moveEastCommand();
            case "south", "s", "5" -> moveSouthCommand();
            case "west", "w", "6" -> moveWestCommand();
            case "inspect", "7" -> {
                if(argument.isBlank()){
                    System.out.println(missingArgStr);
                } else {
                    inspectCommand(argument);
                }
            }
            case "lock", "8" -> {
                if(argument.isBlank()){
                    System.out.println(missingArgStr);
                } else {
                    lockCommand(argument);
                }
            }
            case "unlock", "9" -> {
                if(argument.isBlank()){
                    System.out.println(missingArgStr);
                } else {
                    unlockCommand(argument);
                }
            }
            case "pickup", "10" -> {
                if(argument.isBlank()){
                    System.out.println(missingArgStr);
                } else {
                    pickupCommand(argument);
                }
            }
            case "drop", "11" -> {
                if(argument.isBlank()){
                    System.out.println(missingArgStr);
                } else {
                    dropCommand(argument);
                }
            }
            case "inventory", "i", "12" -> printInventoryString();
            case "exit", "13" -> exit();
            default -> System.out.println(faultyCmdStr);
        }

        if(room.getName().equalsIgnoreCase("exit")){
            win();
        }
    }

    // Eventually I plan to move the bulk of the below method into the Main class, because that's where it belongs
    public void play(Scanner s, DungeonParser parser){
        start = room;
        this.parser = parser;

        //Initiate vars
        String cmdInput;
        String cmd;
        String argument;

        System.out.println("You wake up somewhere unfamiliar to you, how about we try and get home?\n");
        System.out.println("ENTER COMMAND (use 'help' for command menu): \n");

        while(playing){
            if(room.getName().equalsIgnoreCase("exit")){
                win();
            }
            // Grab next line
            cmdInput = s.nextLine();
            // Resetting things
            cmd = "";
            argument = "";

            if (cmdInput.contains(": ")) {
                int colonIdx = cmdInput.indexOf(':');
                argument = cmdInput.substring(colonIdx+2);
                cmd = cmdInput.substring(0,colonIdx).toLowerCase();
            }  else if(cmdInput.contains(":")){
                int colonIdx = cmdInput.indexOf(':');
                argument = cmdInput.substring(colonIdx+1);
                cmd = cmdInput.substring(0,colonIdx).toLowerCase();
            } else if (cmdInput.contains(" ")) {
                int colonIdx = cmdInput.indexOf(' ');
                argument = cmdInput.substring(colonIdx+1);
                cmd = cmdInput.substring(0,colonIdx).toLowerCase();
            } else {
                cmd = cmdInput.toLowerCase();
            }

            cmd = cmd.trim();
            argument = argument.trim();

            playCommand(cmd, argument);
        }
    }

    // Debugging
    private void enableDebugMode(){
        debugging = true;
        System.out.println("Debug enabled...\n");
    }

    // Help
    private void printHelpStr(){
        if (!cheating) {
            System.out.println(helpStr);
        } else {
            System.out.println(cheatHelpStr + helpStr);
        }
    }

    // Look
    private void printRoomStr(){
        System.out.println(room);
    }

    // North
    private void moveNorthCommand(){
        if(moveRoom('n')){
            System.out.println("You went North to " + room.getName() + "\n");
        } else {
            System.out.println("You can't go that way...\n");
        }
    }

    // East
    private void moveEastCommand(){
        if(moveRoom('e')){
            System.out.println("You went East to " + room.getName() + "\n");
        } else {
            System.out.println("You can't go that way...\n");
        }
    }

    // South
    private void moveSouthCommand(){
        if(moveRoom('s')){
            System.out.println("You went South to " + room.getName() + "\n");
        } else {
            System.out.println("You can't go that way...\n");
        }
    }

    // West
    private void moveWestCommand(){
        if(moveRoom('w')){
            System.out.println("You went West to " + room.getName() + "\n");
        } else {
            System.out.println("You can't go that way...\n");
        }
    }

    // Inspect
    private void inspectCommand(String arg){
        Inspectable inspectee;
        if(room.hasItem(arg)){
            inspectee = room.getItemFromName(arg);
        } else if (room.hasCharacter(arg)){
            inspectee = room.getCharacterFromName(arg);
        } else if(room.hasDoor(arg)) {
            inspectee = room.getDoorFromName(arg);
        } else if(arg.equalsIgnoreCase("room") || arg.equalsIgnoreCase(room.getName())) {
            inspectee = room;
        } else {
            inspectee = null;
        }
        if(inspectee != null){
            if(inspectee.inspect()){
                caught();
            }
        } else {
            System.out.println("Are you hallucinating? No such thing exists\n");
        }
    }

    // Lock
    private void lockCommand(String arg){
        Door d;
        // Assign d value
        switch (arg) {
            case "north", "n"   ->     d = room.getDoor('n');
            case "east", "e"    ->     d = room.getDoor('e');
            case "south", "s"   ->     d = room.getDoor('s');
            case "west", "w"    ->     d = room.getDoor('w');
            default             ->     d = room.getDoorFromName(arg);
        }
        // Check we have a Door there, then if we have a key
        if(d == null){
            System.out.println("No such door exists...\n");
        } else if(inventory.hasKeyForDoor(d)) {
            d.lock();
            System.out.println("The door is now locked...\n");
        } else {
            System.out.println("You do not have the key for this door...\n");
        }
    }

    // Unlock
    private void unlockCommand(String arg){
        Door d;
        // Assign d value
        switch (arg) {
            case "north", "n"   ->     d = room.getDoor('n');
            case "east", "e"    ->     d = room.getDoor('e');
            case "south", "s"   ->     d = room.getDoor('s');
            case "west", "w"    ->     d = room.getDoor('w');
            default             ->     d = room.getDoorFromName(arg);
        }
        // Check we have a Door there, then if we have a key
        if(d == null){
            System.out.println("No such door exists...\n");
        } else if(inventory.hasKeyForDoor(d)) {
            d.unlock();
            System.out.println("The door is now unlocked...\n");
        } else {
            System.out.println("You do not have the key for this door...\n");
        }
    }

    // Pick-up
    private void pickupCommand(String arg){
        if(room.hasItem(arg)){
            Item i = room.getItemFromName(arg);
            if(pickUpItem(i)){
                System.out.println("You picked up: " + i.toString());
                System.out.println(inventory);
            } else {
                System.out.println("This Item could not be picked up...\n");
            }
        } else {
            System.out.println("Item does not exist in this Room...\n");
        }
    }

    // Drop
    private void dropCommand(String arg){
        if(hasMKey && arg.equalsIgnoreCase("master key 00")){
            System.out.println("I wouldn't drop that if I were you...\n");
        } else if(inventory.hasItem(arg)){
            Item i = inventory.getItemFromName(arg);
            if(drop(i)){
                System.out.println("You dropped: " + i.toString() + "\n");
            } else {
                System.out.println("Item could not be dropped\n");
            }
        } else {
            System.out.println("You cannot drop this, as you do not have it...\n");
        }
    }

    // Inventory
    private void printInventoryString(){
        System.out.println(inventory);
    }

    // Exit
    private void exit(){
        System.out.println("Don't turn out the lights...\n[CONNECTION TERMINATED]");
        playing = false;
    }

    /*
     * All further functions up to the healthString() function are cheats in game
     * They will not be featured in typical gameplay
     */

    public void getMKeyCheat(){
        if(hasMKey){
            System.out.println("You only get one of those my friend\n");
        } else {
            pickUpItem(parser.generateMasterKey(room));
            System.out.println("M-Key in inventory");
            hasMKey = true;
        }
    }

    public void goToCheat(String arg){
        arg = arg.toLowerCase();
        boolean success = false;
        switch (arg){
            case "north", "n" -> {
                moveNorthCommand();
                success = true;
            }
            case "east", "e" -> {
                moveEastCommand();
                success = true;
            }
            case "south", "s" -> {
                moveSouthCommand();
                success = true;
            }
            case "west", "w" -> {
                moveWestCommand();
                success = true;
            }
            default -> {
                for(Room r : parser.fullRoomArray()){
                    if(r.getName().equalsIgnoreCase(arg)){
                        goToRoom(r);
                        success = true;
                    }
                }
            }
        }
        if(success){
            System.out.println("You are now in " + room.getName() + "\n");
        } else {
            System.out.println("Room not recognized, please try again...\n");
        }
    }

    public String healthString(){
        int i = 0;
        StringBuilder hStr = new StringBuilder("[");
        while(i < healthMax){
            if(i < health){
                hStr.append("*");
            } else {
                hStr.append("-");
            }
            i++;
        }
        hStr.append("]");
        return hStr.toString();
    }

    /**
     * Changes the player objects name to the given string value
     * @param n Name to be assigned
     * @return Name that was assigned to the player
     */
    public String rename(String n){
        name = n;
        return n;
    }

    @Override
    public String inspectString(){
        return "You check yourself out in a nearby mirror. 'Still got it,' you say under your breath";
    }

    @Override
    public boolean inspect(){
        System.out.println(inspectString());
        return false;
    }

    @Override
    public String toString(){
        return name + healthString() + ": " + description;
    }

}
