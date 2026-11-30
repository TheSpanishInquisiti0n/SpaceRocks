package spacerocks.states;

import java.awt.Color;
import java.awt.Graphics2D;

import spacerocks.Fonts;
import spacerocks.GameContext;
import spacerocks.GamePanel;
import spacerocks.gamepad.Gamepad;
import spacerocks.gamepad.Key;

public class PauseState implements GameState {
    private static final Color DIM = new Color(0,0,0,150);//see through #000000 black
    private final GameContext game;
    private final PlayState paused;
    private boolean egg=false;

    public PauseState(GameContext game, PlayState paused){
        this.game = game;
        this.paused=paused;
    }

    @Override 
    public void update(){
        //put something in here if we want all the timers to geek
    }
    
    @Override 
    public void draw(Graphics2D g){
        paused.draw(g); //game in background
        g.setColor(DIM);
        g.fillRect(0, 0, GamePanel.WIDTH, GamePanel.HEIGHT);
        g.setColor(Color.WHITE);
        g.setFont(Fonts.HYPERSPACE_BOLD.deriveFont(48f));
        Fonts.drawCentered(g, "PAUSED", GamePanel.HEIGHT/2-20);
        g.setFont(Fonts.HYPERSPACE.deriveFont(18f));
        Fonts.drawCentered(g, "Press Esc to resume", GamePanel.HEIGHT/2+30);
        if(egg){
            Fonts.drawCentered(g, "Created by Sam Shoemaker", GamePanel.HEIGHT/2+60);
        }
    }

    @Override
    public void checkKeys(Gamepad gamepad){
        if (gamepad.isKeyPressedSingleTrigger(Key.ESCAPE)) {
            game.setState(paused);
        }
        egg = gamepad.isKeyPressed(Key.EGG);
        // this is okay to do because we've already unset escape if it was pressed
        paused.checkKeys(gamepad);
    }
}
