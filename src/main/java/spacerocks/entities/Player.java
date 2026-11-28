package spacerocks.entities;

import java.awt.Graphics2D;
import java.util.List;

import spacerocks.SpaceRocks;

public class Player extends Entity {
    //added per tick
    private static double TURN_SPEED = 0.08;
    private static double THRUST = 0.5;
    private static double FRICTION = 0.99; //so things take a second to slow down
    public static final String SPRITE="/sprites/Player.png";
    public static final int SIZE=20;
    public static final int FIRE_DELAY=15;//frames
    private int cooldown=0;
    public static final int GRACE_FRAMES=SpaceRocks.FPS;//1 second
    private int grace=0;
    
    public Player(){
        super(new Builder().sprite(SPRITE).size(SIZE));
    }

    public Player(Builder b){
        super(b);
    }

    public void rotateLeft(){
        theta -= TURN_SPEED;
    }
    public void rotateRight(){
        theta += TURN_SPEED;
    }
    public void thrust(){
        dx+=Math.cos(theta)*THRUST;
        dy+=Math.sin(theta)*THRUST;
    }

    public List<Bullet> tryShoot(EntityFactory factory){
        if(cooldown>0){
            return List.of();
        }
        cooldown=FIRE_DELAY;
        return shoot(factory);
    }

    @Override
    public void takeHit(){
        if(grace>0){
            return;
        }
        boolean hadShieldUp=shield;
        super.takeHit();
        if(hadShieldUp){
            grace=GRACE_FRAMES;
        }
    }

    public boolean isInvulnerable(){
        return grace>0;
    }

    @Override 
    public void update(){
        dx *= FRICTION;
        dy*=FRICTION;
        if(cooldown>0){
            cooldown--;
        }
        if(grace>0){
            grace--;
        }
        super.update();
    }
    @Override
    public void draw(Graphics2D g){
        //blinks when invulnerable
        if(grace>0&&(grace/5)%2==0){
            return;
        }
        sprite.draw(g, x, y, theta);
    }

    @Override
    public boolean canBeHit(){
        return true;
    }

    @Override 
    public boolean willWrap(){
        return true;
    }
}
