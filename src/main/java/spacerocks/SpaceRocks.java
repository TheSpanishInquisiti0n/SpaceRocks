package spacerocks;

import java.awt.Graphics2D;

import javax.swing.Timer;

import spacerocks.gamepad.Gamepad;
import spacerocks.states.GameState;
import spacerocks.states.TitleState;

public class SpaceRocks implements GameContext{
    public static final int FPS = 60;

    private final GameWindow window;
    private final Timer loop;
    private GameState currentState;
    private final Gamepad gamepad = new Gamepad();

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

    public void setState(GameState nexState){
        currentState = nexState;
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
