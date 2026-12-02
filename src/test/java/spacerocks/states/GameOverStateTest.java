package spacerocks.states;

import org.junit.jupiter.api.Test;
import spacerocks.FakeContext;
import spacerocks.GameContext;
import spacerocks.Pixels;
import spacerocks.gamepad.Key;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class GameOverStateTest {
    private static FakeContext game = FakeContext.get();
    private static GameState state = FakeContext.stateFactory.createState("gameover");
    @Test
    public void testUpdate() {
        game.setState(state);
        game.update();
        // nothing should happen
    }

    @Test
    public void testDraw() {
        game.setState(state);
        game.current.draw(FakeContext.g);
        assertTrue(Pixels.bright(FakeContext.canvas) > 0);
    }

    @Test
    public void testCheckKeys() {
        game.setState(state);
        FakeContext.gamepad.clearKeys();
        FakeContext.gamepad.keyPressed(Key.ENTER);
        game.checkKeys();
        assertEquals("TitleState", game.current.getClass().getSimpleName());

        game.setState(state);
        game.quit = false;
        FakeContext.gamepad.clearKeys();
        FakeContext.gamepad.keyPressed(Key.ESCAPE);
        game.checkKeys();
        assertTrue(game.quit);

        game.setState(state);
        FakeContext.gamepad.clearKeys();
        FakeContext.gamepad.keyPressed(Key.RESTART);
        game.checkKeys();
        assertEquals("PlayState", game.current.getClass().getSimpleName());
    }
}
