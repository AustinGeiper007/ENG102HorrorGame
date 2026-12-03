package ENG102Project;

import javax.xml.parsers.SAXParserFactory;
import java.io.InputStream;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        DungeonParser parser = new DungeonParser();

        System.out.println("Please select a file: ");
        System.out.println("1. Dungeon 1 (Short)");
        System.out.println("2. Dungeon 2 (Long)");
        System.out.println("3. AsyncDoorsDemo (The doors can disappear behind you)");
        System.out.println("4. Overlook Hotel V1 (ENG 102 Horror themed project map)");
        System.out.println("Enter a file name or number from above: ");
        String selection = sc.nextLine().trim();
        String fileName = switch (selection) {
            case "1" -> "exDungeon1.xml";
            case "2" -> "exDungeon2.xml";
            case "3" -> "asyncDoorsDemo.xml";
            case "4" -> "overlookHotelEsc.xml";
            default -> selection;
        };
        System.out.println("File name: " + fileName + "\n");

        SAXParserFactory spf = SAXParserFactory.newInstance();
        try (InputStream dungeon = Main.class.getResourceAsStream(
                "/ENG102Project/dungeons/" + fileName)) {
            if (dungeon == null) {
                throw new IllegalArgumentException("Dungeon resource not found: " + fileName);
            }
            spf.newSAXParser().parse(dungeon, parser);
        }

        Player p = parser.getPlayer();

        System.out.println("Enter name: ");
        String pName = sc.nextLine();
        p.rename(pName);
        System.out.println("Player name: " + p.getName() + "\n");

        p.play(sc, parser);
    }

}
