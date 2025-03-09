package spaceinvaders;

import java.awt.*;
import java.io.File;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import javax.imageio.ImageIO;
import javax.swing.*;

public class ImageSelection {
    private Image shooterImage;
    private Image invaderImage;

    public Image getShooterImage() {
        return shooterImage;
    }

    public Image getInvaderImage() {
        return invaderImage;
    }

    public void setCustomImage(String type, String imagePath) {
        try {
            Image newImage = loadImage(type, imagePath);
            if (newImage != null) {
                if (type.equals("shooter")) {
                    shooterImage = newImage;
                } else if (type.equals("invader")) {
                    invaderImage = newImage;
                }
            }
        } catch (Exception e) {
            GameExceptions.showErrorDialog("Error setting " + type + " image: " + e.getMessage());
        }
    }

    public void setGameImages() {
        shooterImage = loadImage("shooter", "src/spaceinvaders/resources/ShooterImage.png");
        invaderImage = loadImage("invader", "src/spaceinvaders/resources/InvaderImage.png");
    }

    private static Image loadImage(String imageType, String imagePath) {
        try {
            if (imagePath.startsWith("http") || imagePath.startsWith("https")) {
                // Load from URL
                return ImageIO.read(new URL(imagePath));
            } else {
                // Load from local file
                File file = new File(imagePath);
                if (file.exists()) {
                    return ImageIO.read(file);
                } else {
                    throw new IOException("File not found: " + imagePath);
                }
            }
        } catch (MalformedURLException e) {
            GameExceptions.showErrorDialog("Invalid URL for " + imageType + " image: " + e.getMessage());
        } catch (IOException e) {
            GameExceptions.showErrorDialog("Failed to load " + imageType + " image: " + e.getMessage());
        }
        return null;
    }
}