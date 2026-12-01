package spacerocks.entities.enemies;

import spacerocks.entities.Entity;

import java.util.List;
import java.util.Random;

public class Asteroid extends Enemy {
    public static final String SPRITE="/sprites/Asteroid.png";
    public static final int BASE_SIZE=15;
    public static final int BASE_POINTS=50;
    public static final double SPLIT_ANGLE=Math.toRadians(45);

    private final int layer;

    public Asteroid(Builder b, Random random, int layer){
        super(b,random); 
        this.layer = layer;
    }

    void inheritEffects(Asteroid parent){
        if(parent.hadShield){
            giveShield();
        }
        fast=parent.fast;
        refreshTint();
    }

    @Override
    public int getPoints(){
        return BASE_POINTS << layer;
    }

    @Override
    public List<Entity> breakApart(EnemyFactory factory){
        if(layer == 0) {
            return List.of();//children dont break apart
        }
        return List.of(
            factory.createChildAsteroid(this,theta+SPLIT_ANGLE),
            factory.createChildAsteroid(this,theta-SPLIT_ANGLE)
        );
    }

    public int getLayer() {
        return layer;
    }
}
