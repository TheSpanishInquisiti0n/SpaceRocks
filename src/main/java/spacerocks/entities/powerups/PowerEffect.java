package spacerocks.entities.powerups;

import spacerocks.entities.Entity;

import java.awt.Color;

public interface PowerEffect{
    default void apply(Entity e) {}
    // this allows us to make more powerful powerups without needing to alter the existing ones
    default void apply(Entity e, PowerupContext ctx) {
        apply(e);
    }
    Color getColor();
}