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
}