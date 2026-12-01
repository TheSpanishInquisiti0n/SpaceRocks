package spacerocks.entities.powerups;

import spacerocks.states.PlayState;

public class PowerupContext {
    private final PlayState state;

    public PowerupContext(PlayState state) {
        this.state = state;
    }

    public PlayState getState() {
        return state;
    }
}
