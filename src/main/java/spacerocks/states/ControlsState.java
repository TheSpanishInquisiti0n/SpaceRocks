package spacerocks.states;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.event.KeyEvent;

import spacerocks.Fonts;
import spacerocks.GameContext;
import spacerocks.GamePanel;
import spacerocks.entities.powerups.ShieldEffect;
import spacerocks.entities.powerups.SpeedEffect;
import spacerocks.entities.powerups.TeleportEffect;
import spacerocks.entities.powerups.TripleShotEffect;

public class ControlsState implements GameState{
    private static final int SPLIT=GamePanel.WIDTH/2;//keys on left, explanation on right
    private static final int ROW=26;//pixels between lines
    private static final String[][] CONTROLS={
        {"W","Thrust"},
        {"A/D","Turn left/right"},
        {"Space","Shoot"},
        {"Esc","Pause/Exit"},
        {"R","Restart after dying"},
        {"Enter","Title screen/Start game"},
        {"Mystery key","Mystery action"}
    };
    private final GameContext game;

    public ControlsState(GameContext game){
        this.game=game;
    }

    @Override 
    public void update(){
        //nothing goes in here
    }

    @Override
    public void draw(Graphics2D g){
        g.setColor(Color.WHITE);
        g.setFont(Fonts.HYPERSPACE_BOLD.deriveFont(40f));
        Fonts.drawCentered(g, "HOW TO PLAY", 70);
        g.setFont(Fonts.HYPERSPACE_BOLD.deriveFont(22f));
        Fonts.drawCentered(g, "Controls", 125);
        g.setFont(Fonts.HYPERSPACE.deriveFont(16f));
        int y=160;
        for(String[] row:CONTROLS){
            int keyWidth=g.getFontMetrics().stringWidth(row[0]);
            g.drawString(row[0], SPLIT-20-keyWidth, y); //right-aligned against the middle
            g.drawString(row[1], SPLIT+20, y);
            y+=ROW;
        }
        g.setFont(Fonts.HYPERSPACE_BOLD.deriveFont(22f));
        Fonts.drawCentered(g, "Power-ups", 345);
        g.setFont(Fonts.HYPERSPACE.deriveFont(16f));
        g.setColor(ShieldEffect.COLOR);
        Fonts.drawCentered(g, "Blue - shield, takes a hit for you", 380);
        g.setColor(TripleShotEffect.COLOR);
        Fonts.drawCentered(g, "Red - triple shot for 30 seconds", 380+ROW);
        g.setColor(TeleportEffect.COLOR);
        Fonts.drawCentered(g, "Purple - teleports you somewhere random", 380+2*ROW);
        g.setColor(SpeedEffect.COLOR);
        Fonts.drawCentered(g, "Green enemies are faster", 380+3*ROW);
        g.setColor(Color.WHITE);
        g.setFont(Fonts.HYPERSPACE.deriveFont(14f));
        Fonts.drawCentered(g, "Big rock 100pts   Small rock 50pts   UFO 200pts   Power-up 20pts   +1 every second", 515);
        g.setFont(Fonts.HYPERSPACE.deriveFont(16f));
        Fonts.drawCentered(g, "Press Esc/Enter to go back", 565);
    }

    @Override
    public void keyPressed(int keyCode){
        if(keyCode==KeyEvent.VK_ESCAPE||keyCode==KeyEvent.VK_ENTER){
            game.setState(new TitleState(game));
        }
    }

    @Override
    public void keyReleased(int keyCode){
        //nothing goes here
    }
}