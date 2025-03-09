package spaceinvaders;

import javax.swing.*;
import java.io.File;
import java.io.IOException;
import java.net.URL;
import javax.sound.sampled.*;

public class MenuBarHandler {
    private final SpaceInvadersUI gameUI;
    private Clip clip;

    public MenuBarHandler(SpaceInvadersUI gameUI) {
        this.gameUI = gameUI;
    }

    public JMenuBar createMenuBar() {
        JMenuBar menuBar = new JMenuBar();

        JMenu shooterMenu = new JMenu("Shooter Image");
        addImageMenuItems(shooterMenu, "shooter");

        JMenu invaderMenu = new JMenu("Invader Image");
        addImageMenuItems(invaderMenu, "invader");

        JMenu bulletMenu = new JMenu("Bullet Type");
        addBulletMenuItems(bulletMenu);

        JMenu musicMenu = new JMenu("Music");
        addMusicMenuItems(musicMenu);

        menuBar.add(shooterMenu);
        menuBar.add(invaderMenu);
        menuBar.add(bulletMenu);
        menuBar.add(musicMenu);

        return menuBar;
    }

    private void addImageMenuItems(JMenu menu, String type) {
        String[] shooterImages = {
            "src/spaceinvaders/resources/ShooterImage.png",
            "src/spaceinvaders/resources/ShooterImage1.png",
            "src/spaceinvaders/resources/ShooterImage2.png",
            "src/spaceinvaders/resources/ShooterImage3.png",
            "src/spaceinvaders/resources/ShooterImage4.png",
            "src/spaceinvaders/resources/ShooterImage5.png"
        };
    
        String[] invaderImages = {
            "src/spaceinvaders/resources/InvaderImage.png",
            "src/spaceinvaders/resources/InvaderImage1.png",
            "src/spaceinvaders/resources/InvaderImage2.png",
            "src/spaceinvaders/resources/InvaderImage3.png",
            "src/spaceinvaders/resources/InvaderImage4.png",
            "src/spaceinvaders/resources/InvaderImage5.png",
            "src/spaceinvaders/resources/InvaderImage6.png"
        };
    
        // Choose correct image list based on type
        String[] imageOptions = type.equals("shooter") ? shooterImages : invaderImages;
    
        for (String imagePath : imageOptions) {
            JMenuItem menuItem = new JMenuItem(getFileName(imagePath));
            menuItem.addActionListener(e -> {
                gameUI.imageSelection.setCustomImage(type, imagePath);
                gameUI.repaint();
            });
            menu.add(menuItem);
        }
    
        // Option to enter a custom image URL
        JMenuItem customOption = new JMenuItem("Enter Custom Image URL");
        customOption.addActionListener(e -> {
            String url = JOptionPane.showInputDialog("Enter custom image URL or file path:");
            if (url != null && !url.trim().isEmpty()) {
                gameUI.imageSelection.setCustomImage(type, url);
                gameUI.repaint();
            }
        });
        menu.add(customOption);
}

private void addBulletMenuItems(JMenu menu) {
    String[] bulletOptions = {"Circle", "Square", "Triangle"};

    for (String bulletType : bulletOptions) {
        JMenuItem menuItem = new JMenuItem(bulletType);
        menuItem.addActionListener(e -> {
            gameUI.setBulletType(bulletType);
            gameUI.repaint();
        });
        menu.add(menuItem);
    }
}