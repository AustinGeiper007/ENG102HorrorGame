package ENG102Project;

import org.xml.sax.Attributes;
import org.xml.sax.helpers.DefaultHandler;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.ArrayList;
import java.util.Objects;

public class DungeonParser extends DefaultHandler {
    private final ArrayList<Room> rooms = new ArrayList<>();
    private final ArrayList<Door> doors = new ArrayList<>();
    private Player player;

    /* Things to parse checklist
     * + Rooms                            |\__/;|   (`\
     * + Players                        _.|o o  |_   ) )
     * + Maid                         -(((---(((--------
     * + Guard                        __________________
     * + Doors                        |      ESC:      |
     * + Items                        |     Harold     |
     * + Subitems                     |________________|
     * + Keys
     * + Keyholes (custom tag)
     */

    // <editor-fold desc="Temp Var Store">
    // <editor-fold desc="Doors">
    private String doorName;
    private String doorDesc;
    private boolean locked;
    private char doorDirectionChar;
    private Door activeDoor;
    private boolean doorExists;
    // Doors </editor-fold>
    // <editor-fold desc="GC">
    private String characterName;
    private String characterDesc;
    private GameCharacter activeGC;
    // <editor-fold desc="NPC">
    private boolean busy;
    // GC </editor-fold>
    // <editor-fold desc="Item">
    private final Deque<Item> itemStack = new ArrayDeque<>();
    // Item </editor-fold>
    // <editor-fold desc="Room">
    private Room activeRoom;
    private String roomName;
    private String roomDesc;
    // Room </editor-fold>
    // Temp Var Store </editor-fold>

    @Override
    public void startDocument() {
//        System.out.println("Start of document");
    }

    /**
     * First half of custom parser. Primarily grabs nessesary information for the construction of objects in the Game.
     * @param uri The Namespace URI, or the empty string if the
     *        element has no Namespace URI or if Namespace
     *        processing is not being performed.
     * @param localName The local name (without prefix), or the
     *        empty string if Namespace processing is not being
     *        performed.
     * @param qName The qualified name (with prefix), or the
     *        empty string if qualified names are not available.
     * @param attributes The attributes attached to the element.  If
     *        there are no attributes, it shall be an empty
     *        Attributes object.
     */
    @Override
    public void startElement(String uri, String localName, String qName, Attributes attributes) {
//        System.out.println("Start of element: " + qName);
//        for (int i = 0; i < attributes.getLength(); i++) {
//            System.out.println("Attribute name: " + attributes.getLocalName(i) + ", value: " + attributes.getValue(i));
//        }
        switch (qName) {
            case "xml" -> {}
            case "room" -> {
                roomName = attributes.getValue("name");
                roomDesc = attributes.getValue("description");
                activeRoom = new Room(roomName, roomDesc);
            }
            case "player" -> {
                characterName = attributes.getValue("name");
                characterDesc = attributes.getValue("description");
                activeGC = new Player(characterName, characterDesc);
                player = (Player) activeGC;
            }
            case "maid" -> {
                characterName = attributes.getValue("name");
                characterDesc = attributes.getValue("description");
                busy = attributes.getValue("cleaning").equals("true");
                activeGC = new Maid(characterName, characterDesc, busy);
            }
            case "guard" -> {
                characterName = attributes.getValue("name");
                characterDesc = attributes.getValue("description");
                busy = attributes.getValue("sleeping").equals("true");
                activeGC = new Guard(characterName, characterDesc, busy);
            }
            case "item" -> {
                itemStack.push(new Item(
                        attributes.getValue("name"),
                        attributes.getValue("description"),
                        Double.parseDouble(attributes.getValue("weight")),
                        Boolean.parseBoolean(attributes.getValue("carryable")),
                        Boolean.parseBoolean(attributes.getValue("hidden"))
                ));
            }
            case "key" -> {
                String ds = attributes.getValue("door");
                if(ds == null || ds.isBlank()){
                    itemStack.push(new Key(
                            attributes.getValue("name"),
                            attributes.getValue("description"),
                            Double.parseDouble(attributes.getValue("weight")),
                            Boolean.parseBoolean(attributes.getValue("hidden"))
                    ));
                } else {
                    itemStack.push(new Key(
                            attributes.getValue("name"),
                            attributes.getValue("description"),
                            attributes.getValue("door"),
                            Double.parseDouble(attributes.getValue("weight")),
                            Boolean.parseBoolean(attributes.getValue("hidden"))
                    ));
                }
            }
            case "keyhole" -> {
                Key k = (Key) itemStack.peek();
                k.addDoorString(attributes.getValue("door"));
            }
            case "door" -> {
                doorName = attributes.getValue("name");
                doorDirectionChar = attributes.getValue("direction").charAt(0);
                for(Door d: doors){
                    if(Objects.equals(d.getName(), doorName)){
                        doorExists = true;
                        activeDoor = d;
                        activeRoom.setDoor(activeDoor, doorDirectionChar);
                        break;
                    }
                }
                if(!doorExists){
                    doorDesc = attributes.getValue("description");
                    locked = attributes.getValue("locked").equals("true");
                    activeDoor = new Door(doorName, doorDesc, locked);
                    doors.add(activeDoor);
                    activeRoom.setDoor(activeDoor, doorDirectionChar);
                }
            } default -> throw new IllegalArgumentException();
        }
    }

    /**
     * Second part of the custome parser. Adds new objects to their rooms and when rooms are closed, adds them to the rooms array.
     * @param uri The Namespace URI, or the empty string if the
     *        element has no Namespace URI or if Namespace
     *        processing is not being performed.
     * @param localName The local name (without prefix), or the
     *        empty string if Namespace processing is not being
     *        performed.
     * @param qName The qualified name (with prefix), or the
     *        empty string if qualified names are not available.
     */
    @Override
    public void endElement(String uri, String localName, String qName) {
//        System.out.println("End of element: " + qName);
        switch (qName) {
            case "xml", "castle", "keyhole" -> {}
            case "room" -> {
                rooms.add(activeRoom);
                roomName = "";
                roomDesc = "";
                activeRoom = null;
            }
            case "player" -> {
                activeRoom.addCharacter(activeGC);
                characterName = "";
                characterDesc = "";
                activeGC = null;
            }
            case "maid", "guard" -> {
                activeRoom.addCharacter(activeGC);
                characterName = "";
                characterDesc = "";
                busy = false;
                activeGC = null;
            }
            case "item", "key" -> {
                Item completedItem = itemStack.pop();

                if (itemStack.isEmpty()) {
                    activeRoom.addItem(completedItem);
                } else {
                    itemStack.peek().addSubItem(completedItem);
                }
            }
            case "door" -> {
                doorName = "";
                doorDesc = "";
                doorDirectionChar = 'x';
                doorExists = false;
                activeDoor = null;
            }
            default -> throw new IllegalArgumentException();
        }
    }

    @Override
    public void endDocument() {
//        System.out.println("End of document");
//        for(Room r : rooms){
//            System.out.println(r);
//        }
    }

    public ArrayList<Room> fullRoomArray(){
        return new ArrayList<>(rooms);
    }

    public Key generateMasterKey(Room r){
        Key k = new Key("MASTER KEY 00", "CHEATED IN MASTER KEY", 0.0, false);
        for(Door d : doors){
            k.addDoorString(d.getName());
        }
        r.addItem(k);
        return k;
    }

    public Player getPlayer(){
        return player;
    }
}
