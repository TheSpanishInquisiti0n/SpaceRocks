package spacerocks;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.image.BufferedImage;

import javax.swing.JFrame;

import spacerocks.entities.enemies.Asteroid;
import spacerocks.entities.Sprite;

class GameWindow{
    private static final int ICON_SIZE=64;
    private final JFrame frame;
    private final GamePanel panel;

    public GameWindow(SpaceRocks game) {
        frame = new JFrame("Space Rocks"); // Title Bar
        frame.setIconImage(makeIcon()); //for the little image in the window title

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); //closing the window terminates program
        frame.setResizable(false); //panel is a fixed size, so the window is too

        panel = new GamePanel(game); //the window contains the panel, the panel does the drawing
        frame.add(panel);
        frame.pack(); //sizes the window to fit the panel's preferred size

        frame.setLocationRelativeTo(null); //center of screen
        frame.setVisible(true); //pops up on your screen
        panel.requestFocusInWindow(); //so key presses go to the panel
    }

    private static Image makeIcon(){
        BufferedImage icon=new BufferedImage(ICON_SIZE, ICON_SIZE, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g=icon.createGraphics();
        g.setColor(Color.BLACK);
        g.fillRect(0, 0, ICON_SIZE, ICON_SIZE);
        new Sprite(Asteroid.SPRITE,ICON_SIZE-8).draw(g,ICON_SIZE/2.0,ICON_SIZE/2.0,0);
        g.dispose();
        return icon;
    }

    public void close(){
        frame.dispose();
    }

    public GamePanel getPanel(){
        return panel;
    }
}
