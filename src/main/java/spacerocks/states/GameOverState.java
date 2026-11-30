package spacerocks.states;

import java.awt.Color;
import java.awt.Graphics2D;

import spacerocks.Fonts;
import spacerocks.GameContext;
import spacerocks.GamePanel;
import spacerocks.gamepad.Gamepad;
import spacerocks.gamepad.Key;

public class GameOverState implements GameState {
private final GameContext game;
private final int score; //from play state

    public GameOverState(GameContext game, int score){
        this.game = game;
        this.score = score; // will be inherited from play state
    }

    @Override 
    public void update(){
        // legally required to be here but nothing going on
    }
    
    @Override 
    public void draw(Graphics2D g){
        g.setColor(Color.WHITE);
        g.setFont(Fonts.HYPERSPACE_BOLD.deriveFont(48f));
        Fonts.drawCentered(g, "GAME OVER", GamePanel.HEIGHT/2-60);
        g.setFont(Fonts.HYPERSPACE.deriveFont(28f));
        Fonts.drawCentered(g, "Score: "+score, GamePanel.HEIGHT/2);
        g.setFont(Fonts.HYPERSPACE.deriveFont(18f));
        Fonts.drawCentered(g, "Press R to restart", GamePanel.HEIGHT/2+60);
        Fonts.drawCentered(g, "Press Enter to return to the title screen", GamePanel.HEIGHT/2+90);
        Fonts.drawCentered(g, "Press Esc to quit", GamePanel.HEIGHT/2+120);
    }

    @Override
    public void checkKeys(Gamepad gamepad) {
        if (gamepad.isKeyPressedSingleTrigger(Key.ENTER)) {
            game.setState("title");
        }
        if (gamepad.isKeyPressedSingleTrigger(Key.ESCAPE)) {
            game.quit();
        }
        if (gamepad.isKeyPressedSingleTrigger(Key.RESTART)) {
            game.setState("play");
        }
    }
}
