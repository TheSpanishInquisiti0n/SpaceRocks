package spacerocks.entities.enemies;

import spacerocks.entities.Entity;

import java.util.List;
import java.util.Random;

public class Asteroid extends Enemy {
    public static final String SPRITE="/sprites/Asteroid.png";
    public static final int SIZE=30;
    public static final int CHILD_SIZE=15;
    public static final int POINTS=100;
    public static final int CHILD_POINTS=50;
    public static final double SPLIT_ANGLE=Math.toRadians(45);

    private final boolean child;

    public Asteroid(Builder b, Random random, boolean child){
        super(b,random); 
        this.child=child;
    }

    void inheritEffects(Asteroid parent){
        if(parent.hadShield){
            giveShield();
        }
        fast=parent.fast;
        refreshTint();
    }

    public boolean isChild(){
        return child;
    }

    @Override
    public int getPoints(){
        return child?CHILD_POINTS:POINTS;
    }

    @Override
    public List<Entity> breakApart(EnemyFactory factory){
        if(child){
            return List.of();//children dont break apart
        }
        return List.of(
            factory.createChildAsteroid(this,theta+SPLIT_ANGLE),
            factory.createChildAsteroid(this,theta-SPLIT_ANGLE)
        );
    }
}
