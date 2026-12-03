package ENG102Project;

public class OldTestMain {

    // Some old test code that I wanted to move to a new home
    static void main(String[] args){
        Room r = new Room("Kitchen", "Theres a stove and 2 cooks");

        System.out.println(r);

        Maid cook1 = new Maid("Jose", "He's short", false);
        Maid cook2 = new Maid("Andrea", "He's tall", false);
        Guard soldier1 = new Guard("Charlotte", "She has a broadsword", false);
        Guard soldier2 = new Guard("Natasha", "She has a pistol", false);

        System.out.println(cook1);
        System.out.println(cook2);

        System.out.println(soldier1);
        System.out.println(soldier2);

        r.addCharacter(cook1);
        System.out.println(r);

        r.addCharacter(cook2);
        System.out.println(r);

        r.addCharacter(soldier1);
        System.out.println(r);

        r.addCharacter(soldier2);
        System.out.println(r);

        Door d1 = new Door("Door1", "Test Door 1", false);
        Door d2 = new Door("Door 2", "Test Door 2", true);
        Door d3 = new Door("Door 2", "Test Door 2", false);

        r.setDoor(d1, 'n');
        System.out.println(r);

        r.setDoor(d2, 'e');
        System.out.println(r);

        r.setDoor(d3, 's');
        System.out.println(r);

        d1.lock();
        d2.unlock();
        d3.toggleLock();
        System.out.println(r);

        Item bobbin = new Item("Bobbin", "Random bobbin. It's of little to no value", 0.1, true, false);
        System.out.println(bobbin);

        Key key1 = new Key("Rusty Key", "A old key conjured of nothing", "The key to that one door that doesn't exist", 0.0, false);
        System.out.println(key1);

        Player p1 = new Player("Player", "You, the player");
        System.out.println(p1);
    }
}
