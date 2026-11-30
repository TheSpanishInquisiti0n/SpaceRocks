package spacerocks.states;

import spacerocks.GameContext;
import spacerocks.gamepad.Gamepad;

import java.awt.Graphics2D;

public abstract class DecoratedGameState implements GameState {
    final GameState inner;
    final GameContext game;

    public DecoratedGameState(GameContext game, GameState inner) {
        this.inner = inner;
        this.game = game;
    }

    public GameState getInner() {
        return inner;
    }

    @Override
    public void update() {
        inner.update();
    }

    @Override
    public void draw(Graphics2D g) {
        inner.draw(g);
    }

    @Override
    public void checkKeys(Gamepad gamepad) {
        inner.checkKeys(gamepad);
    }
}
