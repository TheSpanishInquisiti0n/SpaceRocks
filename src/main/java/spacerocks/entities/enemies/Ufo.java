package spacerocks.entities.enemies;

import java.awt.Graphics2D;
import java.util.List;
import java.util.Random;

import spacerocks.SpaceRocks;
import spacerocks.entities.Bullet;
import spacerocks.entities.Entity;
import spacerocks.entities.EntityFactory;

public class Ufo extends Enemy {
    public static final String SPRITE="/sprites/Ufo2.png";
    public static final int SIZE=40;
    public static final int POINTS=200;
    public static final int MIN_FIRE_DELAY=(int)(1.5*SpaceRocks.FPS);
    public static final int MAX_FIRE_DELAY=3*SpaceRocks.FPS;
    public static final double AIM_ERROR=Math.toRadians(10);//misses by up to 10 degrees
    private int cooldown;

    public Ufo(Builder b,Random random){
        super(b,random);
        cooldown=nextDelay();
    }

    @Override
    public int getPoints(){
        return POINTS;
    }

    @Override
    public List<Bullet> fireAt(Entity target, EntityFactory factory){
        cooldown--;
        if(cooldown>0){
            return List.of();
        }
        cooldown=nextDelay();
        double aim=Math.atan2(target.getY()-y,target.getX()-x);
        theta=aim+(random.nextDouble()*2-1)*AIM_ERROR;
        return shoot(factory);
    }

    private int nextDelay(){
        return MIN_FIRE_DELAY+random.nextInt(MAX_FIRE_DELAY-MIN_FIRE_DELAY+1);
    }

    @Override
    public void draw(Graphics2D g){
        sprite.draw(g,x,y,0);//always upright, theta is where the ufo aims
    }
}
