package spacerocks.states;

import java.awt.Color;
import java.awt.Graphics2D;
import java.util.Random;

import spacerocks.Fonts;
import spacerocks.GameContext;
import spacerocks.GamePanel;
import spacerocks.entities.EntityFactory;
import spacerocks.entities.enemies.EnemyFactory;
import spacerocks.entities.powerups.PowerupFactory;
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
            game.setState(new TitleState(game));
        }
        if (gamepad.isKeyPressedSingleTrigger(Key.ESCAPE)) {
            game.quit();
        }
        if (gamepad.isKeyPressedSingleTrigger(Key.RESTART)) {
            game.setState(new PlayState(game, new EntityFactory(new Random()), new EnemyFactory(new Random()), new PowerupFactory(new Random())));
        }
    }
}
