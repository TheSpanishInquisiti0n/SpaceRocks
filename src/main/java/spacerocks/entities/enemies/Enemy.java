package spacerocks.entities.enemies;

import spacerocks.entities.Entity;

import java.awt.Graphics2D;
import java.util.List;
import java.util.Random;

public abstract class Enemy extends Entity {
    protected static double VELOCITY = 2; //not accel, constant
    protected final Random random;

    protected Enemy(Builder b,Random random){
        super(b);
        this.random=random;
    }

    @Override
    public void draw(Graphics2D g){
        sprite.draw(g,x,y,theta);
    } 

    @Override
    public void update(){
        super.update();
    }

    @Override
    public boolean canBeHit(){
        return true;
    }

    @Override 
    public boolean willWrap(){
        return true;
    }

    public void inheritEffects(Enemy parent){
        if(parent.hadShield){
            giveShield();
        }
        fast=parent.fast;
        refreshTint();
    }
}
