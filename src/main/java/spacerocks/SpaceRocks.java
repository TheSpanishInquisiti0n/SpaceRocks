package spacerocks;

import java.awt.Graphics2D;
import java.util.Random;

import javax.swing.Timer;

import spacerocks.entities.EntityFactory;
import spacerocks.entities.enemies.EnemyFactory;
import spacerocks.entities.powerups.PowerupFactory;
import spacerocks.gamepad.Gamepad;
import spacerocks.states.DecoratedGameState;
import spacerocks.states.GameState;
import spacerocks.states.StateFactory;
import spacerocks.states.TitleState;

public class SpaceRocks implements GameContext{
    public static final int FPS = 60;

    private final GameWindow window;
    private final Timer loop;
    private GameState currentState;
    private final Gamepad gamepad = new Gamepad();
    private final Random rand = new Random();
    private final StateFactory stateFactory = new StateFactory(this, new EntityFactory(rand), new EnemyFactory(rand), new PowerupFactory(rand));

    public SpaceRocks(){
        currentState = new TitleState(this);
        window = new GameWindow(this); //SpaceRocks creates the window

        //main game loop, ~60 times a second (1000/60 = 16ms per frame)
        loop = new Timer(1000 / FPS, _ -> {
            currentState.checkKeys(gamepad);
            currentState.update();
            window.getPanel().repaint();

        });
        loop.start();
    }

    private void setState(GameState nextState){
        currentState = nextState;
    }

    public GameState getState(){
        return currentState;
    }

    public void setState(String next) {
        GameState nextState = stateFactory.createState(next);
        if (nextState != null) setState(nextState);
    }

    public void pause() {
        currentState = stateFactory.createPauseState(currentState);
    }

    // this is a little bit hacky imo, but I think it's good enough typechecking
    public void resume() {
        if (currentState instanceof DecoratedGameState){
            currentState = ((DecoratedGameState) currentState).getInner();
        }
    }

    public void draw(Graphics2D g){
        currentState.draw(g);
    }

    public void keyPressed(int keyCode){
        gamepad.keyPressed(keyCode);
    }

    public void keyReleased(int keyCode){
        gamepad.keyReleased(keyCode);
    }

    public void quit(){
        loop.stop();
        window.close();
    }
}
