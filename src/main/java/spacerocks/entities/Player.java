package spacerocks.entities;

import java.awt.Graphics2D;

public class Player extends Entity {
    //added per tick
    private static double TURN_SPEED = 0.08;
    private static double THRUST = 0.5;
    private static double FRICTION = 0.99; //so things take a second to slow down
    public static final String SPRITE="/sprites/Player.png";
    public static final int SIZE=32;
    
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
    @Override 
    public void update(){
        dx *= FRICTION;
        dy*=FRICTION;
        super.update();
    }
    @Override
    public void draw(Graphics2D g){
        sprite.draw(g, x, y, theta);
    }

    @Override 
    public boolean willWrap(){
        return true;
    }
}
