package spacerocks;

import spacerocks.states.GameState;

public interface GameContext{
    void setState(String nextState);
    GameState getState();
    void quit();
    void pause();
    void resume();
}

//for the context class for updating gamestates through spacrocks
//spacerocks will implement this, done now
