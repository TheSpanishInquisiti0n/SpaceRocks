package spacerocks.states;

import spacerocks.gamepad.Gamepad;

import java.awt.Graphics2D;

public interface GameState{
    //interface for all the individual states, each will implement this
    void update(); //does all the movement and collision checks 60 times/s
    void draw(Graphics2D g); //draws the screen for each state
    void checkKeys(Gamepad gamepad); //updates all logic related to inputs
}