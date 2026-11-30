package spacerocks.entities.powerups;

import spacerocks.entities.Entity;

import java.awt.Color;

public interface PowerEffect{
    void apply(Entity e);
    Color getColor();
}