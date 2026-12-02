package spacerocks.states;

import org.junit.jupiter.api.Test;
import spacerocks.FakeContext;
import spacerocks.GameContext;
import spacerocks.Peek;
import spacerocks.Pixels;
import spacerocks.gamepad.Key;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class PauseStateTest {
    private static FakeContext game = FakeContext.get();
    private static GameState state = FakeContext.stateFactory.createPauseState(FakeContext.stateFactory.createState("title"));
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
        FakeContext.gamepad.keyPressed(Key.ESCAPE);
        game.checkKeys();
        assertEquals("TitleState", game.current.getClass().getSimpleName());

        game.setState(state);
        FakeContext.gamepad.clearKeys();
        FakeContext.gamepad.keyPressed(Key.EGG);
        game.checkKeys();
        assertTrue(Peek.getBoolean(state, "egg"));

        // inputs are passed through to the inner state
        game.setState(state);
        FakeContext.gamepad.clearKeys();
        FakeContext.gamepad.keyPressed(Key.CONTROLS);
        game.checkKeys();
        assertEquals("ControlsState", game.current.getClass().getSimpleName());
    }
}
