package ENG102Project;

public class Maid extends NPC{

    /**
     * Subclass of NPC representing a character in the game
     * @param name String representing the name of the Maid as seen by the player
     * @param description String representing the description of the Maid as seen by the player
     * @param busy Boolean indicating whether the Maid is preoccupied
     */
    public Maid(String name, String description, boolean busy){
        super(name, description, busy);
    }
}
