package spacerocks.entities.powerups;

import spacerocks.entities.Entity;
import spacerocks.entities.Player;
import spacerocks.entities.enemies.Asteroid;
import spacerocks.entities.enemies.Ufo;
import spacerocks.states.PlayState;

import java.awt.*;

public class CloneEffect implements PowerEffect {
    public static final Color COLOR=new Color(220, 100,255);// #DC64FF
    private final double x;
    private final double y;

    public CloneEffect(double x, double y) {
        this.x = x;
        this.y = y;
    }

    @Override
    public void apply(Entity e, PowerupContext ctx){
        PlayState state = ctx.getState();
        try {
            switch (e.getClass().getSimpleName()) {
                case "Asteroid":
                    assert e instanceof Asteroid;
                    Asteroid clonedAsteroid = state.getEnemyFactory().cloneAsteroid((Asteroid) e);
                    clonedAsteroid.teleport(x, y);
                    state.addEntity(clonedAsteroid);
                    break;
                case "Ufo":
                    assert e instanceof Ufo;
                    Ufo clonedUfo = state.getEnemyFactory().cloneUfo((Ufo) e);
                    clonedUfo.teleport(x, y);
                    state.addEntity(clonedUfo);
                    break;
                // currently it just works as a teleport powerup for a player
                case "Player":
                    assert e instanceof Player;
                    // todo
                    e.teleport(x, y);
                    break;
                default:
                    System.err.println("Can't clone entity of type: " + e.getClass().getSimpleName());
            }
        }
        catch (AssertionError error) {
            System.err.println(error.getMessage());
        }
    }

    @Override
    public Color getColor(){
        return COLOR;
    }
}
