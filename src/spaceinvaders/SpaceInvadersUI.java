package spaceinvaders;

import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.Random;
import javax.swing.*;

public class SpaceInvadersUI extends JPanel implements ActionListener, KeyListener {
    public boolean shooting = false;
    private final Timer timer;
    public ArrayList<InvaderBox> invaderboxes;
    public ArrayList<Bullet> bullets;
    public Random random;
    public boolean moveLeft, moveRight;
    private final ListenerActions listenerActions;
    public final ImageSelection imageSelection;
    private final PaintingActions paintingActions;
    private int shooter_width = 50;
    private int shooter_height = 60;
    private int shooter_X_Coordinate = 200;
    private String bulletType = "Triangle"; // Default bullet shape

    // Constructor
    public SpaceInvadersUI() {
        timer = new Timer(20, this); // 20ms delay for smoother animations
        invaderboxes = new ArrayList<>();
        bullets = new ArrayList<>();
        random = new Random();
        moveLeft = false;
        moveRight = false;
        listenerActions = new ListenerActions();
        imageSelection = new ImageSelection();
        paintingActions = new PaintingActions();

        // Set images
        imageSelection.setGameImages();

        setFocusable(true);
        addKeyListener(this);
        timer.start();

        // Initialize menu bar
        SwingUtilities.invokeLater(this::setMenuBar);
    }

    private void setMenuBar() {
        JFrame parentFrame = (JFrame) SwingUtilities.getWindowAncestor(this);
        if (parentFrame != null) {
            MenuBarHandler menuBarHandler = new MenuBarHandler(this);
            parentFrame.setJMenuBar(menuBarHandler.createMenuBar());
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        listenerActions.updatePositions(this);
        repaint();
    }

    @Override
    public void keyPressed(KeyEvent e) {
        listenerActions.keyPressed(e, this);
    }

    @Override
    public void keyReleased(KeyEvent e) {
        listenerActions.keyReleased(e, this);
    }

    @Override
    public void keyTyped(KeyEvent e) {
        // Not used, following Interface Segregation Principle
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        setBackground(Color.BLACK);

        // Draw shooter
        paintingActions.drawShooter(g, this);

        // Draw invaders
        paintingActions.drawInvaders(g, invaderboxes, imageSelection.getInvaderImage(), this);

        // Draw bullets with different shapes
        drawBullets(g);
    }

    private void drawBullets(Graphics g) {
        g.setColor(Color.YELLOW);
        for (Bullet bullet : bullets) {
            switch (bulletType) {
                case "Circle":
                    g.fillOval(bullet.x - 5, bullet.y, 10, 10);
                    break;
                case "Square":
                    g.fillRect(bullet.x - 5, bullet.y, 10, 10);
                    break;
                default: // Triangle (default)
                    int[] xPoints = { bullet.x, bullet.x - 5, bullet.x + 5 };
                    int[] yPoints = { bullet.y, bullet.y + 10, bullet.y + 10 };
                    g.fillPolygon(xPoints, yPoints, 3);
                    break;
            }
        }
    }

    public int getShooterWidth() {
        return shooter_width;
    }

    public int getShooterHeight() {
        return shooter_height;
    }

    public int getShooter_X_Coordinate() {
        return shooter_X_Coordinate;
    }

    public void setShooter_X_Coordinate(int shooter_X) {
        shooter_X_Coordinate = shooter_X;
    }

    // Method to set bullet type from menu selection
    public void setBulletType(String bulletType) {
        this.bulletType = bulletType;
        System.out.println("Bullet type set to: " + bulletType);
    }

    // Method to play selected music from the menu
    public void playMusic(String musicPath) {
        System.out.println("Playing music: " + musicPath);
        // Future enhancement: Add actual music playback logic
    }

    // Inner class representing falling invader boxes
    public class InvaderBox {
        int x, y, size;

        public InvaderBox(int x, int y, int size) {
            this.x = x;
            this.y = y;
            this.size = size;
        }
    }

    // Inner class representing bullets
    public class Bullet {
        int x, y;

        public Bullet(int x, int y) {
            this.x = x;
            this.y = y;
        }
    }
}
