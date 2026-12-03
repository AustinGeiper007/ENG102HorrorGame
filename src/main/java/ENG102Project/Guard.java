package ENG102Project;

public class Guard extends NPC {

    /**
     * Guard class instantiator. One of the NPC types for the game
     * @param name Name of the Guard as seen by the player
     * @param description Description of the Guard as seen by the player
     * @param busy Boolean value for whether the Guard NPC is preoccupied
     */
    public Guard(String name, String description, boolean busy){
        super(name, description, busy);
    }
}
