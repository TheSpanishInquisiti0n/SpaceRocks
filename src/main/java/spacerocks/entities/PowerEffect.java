package spacerocks.entities;

import java.awt.Color;

public interface PowerEffect{
    void apply(Entity e);
    Color getColor();
}