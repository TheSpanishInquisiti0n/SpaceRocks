package spacerocks.entities;

import java.awt.Graphics2D;

import spacerocks.GamePanel;

public class Bullet extends Entity {
    public static final String SPRITE="/sprites/bullet.png";
    public static final int SIZE=6;
    public static final double SPEED=10;
    public static final int LIFETIME=60;//in frames
    private final Entity owner; //so you cant die from your own bullet
    private int age=0;

    public Bullet(Builder b,Entity owner){
        super(b);
        this.owner=owner;
    }

    private boolean isOffScreen(){
        return x<0||x>GamePanel.WIDTH||y<0||y>GamePanel.HEIGHT;
    }

    public Entity getOwner(){
        return owner;
    }

    @Override
    public void update(){
        super.update();
        age++;
        if(age>LIFETIME||isOffScreen()){
            kill();
        }
    }

    @Override 
    public void draw(Graphics2D g){
        sprite.draw(g,x,y,theta);
    }

    @Override
    public boolean willWrap(){
        return false;
    }

}
