package ENG102Project;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

public class Reference1IMGOpener {

    static void main(String[] args) {
        // Path to your image file
        String imagePath = "src/main/java/myTextGame/img/test_pattern.png";

        try {
            // 1. Read the image file into a BufferedImage
            File imageFile = new File(imagePath);
            BufferedImage bufferedImage = ImageIO.read(imageFile);

            if (bufferedImage == null) {
                System.out.println("Error: Could not read the image file.");
                return;
            }

            // 2. Create the JFrame window
            JFrame frame = new JFrame("Image Viewer");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

            // 3. Put the image inside a JLabel
            ImageIcon imageIcon = new ImageIcon(bufferedImage);
            JLabel label = new JLabel(imageIcon);
            frame.getContentPane().add(label);

            // 4. Size the frame to fit the image and show it
            frame.pack();
            frame.setLocationRelativeTo(null); // Center on screen
            frame.setVisible(true);

            // 5. Automatically close the window after 5 seconds (5000 milliseconds)
            // Remove or adjust this timer if you prefer to close it manually
            Timer timer = new Timer(800, e -> {
                frame.dispose(); // Close and free window resources
                System.out.println("Window closed automatically.");
            });
            timer.setRepeats(false); // Only run once
            timer.start();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

