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

public class TitleState implements GameState {
    private final GameContext game;

    public TitleState(GameContext game){
        this.game = game;
    }

    @Override 
    public void update(){
        //title screen doesn't have any moving objects
        //required by the interface though, cant delete this
    }
    
    @Override 
    public void draw(Graphics2D g){
        //hyperspace is now a legal font, see Fonts.java
        g.setColor(Color.WHITE);
        g.setFont(Fonts.HYPERSPACE_BOLD.deriveFont(48f));
        g.drawString("SPACE ROCKS", GamePanel.WIDTH/2-160, GamePanel.HEIGHT/2-40);

        g.setFont(Fonts.HYPERSPACE.deriveFont(20f));
        g.drawString("Press Enter to start", GamePanel.WIDTH/2-120, GamePanel.HEIGHT/2+20);

        g.setFont(Fonts.HYPERSPACE.deriveFont(16f));
        Fonts.drawCentered(g,"Press C for how to play",GamePanel.HEIGHT/2+60);
        Fonts.drawCentered(g, "Press Esc to quit",GamePanel.HEIGHT/2+90);
    }

    @Override
    public void checkKeys(Gamepad gamepad) {
        if (gamepad.isKeyPressedSingleTrigger(Key.ENTER)) {
            game.setState(new PlayState(game, new EntityFactory(new Random()), new EnemyFactory(new Random()), new PowerupFactory(new Random())));
        }
        if (gamepad.isKeyPressedSingleTrigger(Key.ESCAPE)) {
            game.quit();
        }
        if (gamepad.isKeyPressedSingleTrigger(Key.CONTROLS)) {
            game.setState(new ControlsState(game));
        }
    }
}
