package spacerocks;

import spacerocks.entities.EntityFactory;
import spacerocks.entities.enemies.EnemyFactory;
import spacerocks.entities.powerups.PowerupFactory;
import spacerocks.gamepad.Gamepad;
import spacerocks.states.DecoratedGameState;
import spacerocks.states.GameState;
import spacerocks.states.StateFactory;

import java.awt.*;
import java.awt.font.FontRenderContext;
import java.awt.font.GlyphVector;
import java.awt.geom.AffineTransform;
import java.awt.image.BufferedImage;
import java.awt.image.BufferedImageOp;
import java.awt.image.ImageObserver;
import java.awt.image.RenderedImage;
import java.awt.image.renderable.RenderableImage;
import java.text.AttributedCharacterIterator;
import java.util.Map;
import java.util.Random;

public class FakeContext implements GameContext{
    public static final Random rand = new Random(42);
    public static final EntityFactory entityFactory = new EntityFactory(rand);
    public static final EnemyFactory enemyFactory = new EnemyFactory(rand);
    public static final PowerupFactory powerupFactory = new PowerupFactory(rand);
    public static final Gamepad gamepad = new Gamepad();
    public static final FakeContext game = new FakeContext();
    //public static final GamePanel panel = new GamePanel(game);
    public static final BufferedImage canvas = Pixels.canvas();
    public static final Graphics2D g = canvas.createGraphics();
    public static final StateFactory stateFactory = new StateFactory(game, entityFactory, enemyFactory, powerupFactory);

    public GameState current;
    public boolean quit;
    @Override public void setState(String next){current = stateFactory.createState(next);}
    public void setState(GameState next){current = next;}
    @Override public GameState getState(){return current;}
    @Override public void quit(){quit = true;}
    @Override public void pause(){current = stateFactory.createPauseState(current);}
    @Override public void resume(){current = ((DecoratedGameState)current).getInner();}

    public void update(){current.update();}
    public void checkKeys(){current.checkKeys(gamepad);}

    private FakeContext(){}
    public static FakeContext get() {
        return game;
    }
}

