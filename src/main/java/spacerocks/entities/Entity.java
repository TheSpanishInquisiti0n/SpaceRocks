package spacerocks.entities;

import java.awt.Color;
import java.awt.Graphics2D;
import java.util.List;

import spacerocks.GamePanel;
import spacerocks.entities.enemies.EnemyFactory;
import spacerocks.entities.powerups.CloneEffect;
import spacerocks.entities.powerups.ShieldEffect;
import spacerocks.entities.powerups.SpeedEffect;
import spacerocks.entities.powerups.TripleShotEffect;

public abstract class Entity {
    protected double x, y, theta;
    protected double dx, dy, dtheta;
    protected boolean alive = true;
    protected final HitBox hitBox;
    protected final Sprite sprite;
    public static final double HITBOX_SCALE=0.8; //percentage of sprite size
    protected FireStrategy fireStrategy=new SingleShot(); //single by default, powerups will change
    protected boolean shield=false;
    protected boolean hadShield=false;
    protected boolean fast=false;
    protected boolean isClone;
    protected Builder b;
    
    protected Entity(Builder b){
        this.b = b;
        x=b.x;
        y=b.y;
        theta=b.theta;
        dx=b.dx;
        dy=b.dy;
        dtheta=b.dtheta;
        sprite=new Sprite(b.path,b.size);
        isClone = b.isClone;
        double radius=b.radius;
        if(radius<0){
            radius=HITBOX_SCALE*(sprite.getWidth()+sprite.getHeight())/4.0;
        }
        hitBox=new HitBox(this,radius);
    }

    //needs update method just x+dx, y+dy
    public void update(){
        x += dx;
        y+=dy;
        theta += dtheta;
        wrap();
    }

    public abstract void draw(Graphics2D g);

    public double getX(){
        return x;
    }

    public double getY(){
        return y;
    }

    public double getTheta(){
        return theta;
    }

    public double getDx(){
        return dx;
    }

    public double getDy(){
        return dy;
    }

    public HitBox getHitBox(){
        return hitBox;
    }

    public boolean isAlive(){
        return alive;
    }

    public void kill(){
        alive = false;
    }

    public void takeHit(){
        if(shield){
            shield=false;
            refreshTint();
            return;
        }
        kill();
    }

    //powerup effects
    public void giveShield(){
        shield=true;
        hadShield=true;
        refreshTint();
    }

    public boolean hasShield(){
        return shield;
    }

    public void speedUp(double factor){
        if(fast){
            return;
        }
        dx*=factor;
        dy*=factor;
        fast=true;
        refreshTint();
    }

    public boolean isFast(){
        return fast;
    }

    public void teleport(double x,double y){
        this.x=x;
        this.y=y;
    }

    protected Color currentTint(){
        if(shield){
            return ShieldEffect.COLOR;
        }
        if(fireStrategy instanceof TripleShot){
            return TripleShotEffect.COLOR;
        }
        if(fast){
            return SpeedEffect.COLOR;
        }
        if (isClone) {
            return CloneEffect.COLOR;
        }
        return null;
    }

    protected void refreshTint(){
        sprite.setTint(currentTint());
    }

    //will be overridden dw, powerup uses this though
    public boolean canBeHit(){
        return false;
    }

    public int getPoints(){
        return 0; //will be overridden
    }

    public List<Entity> breakApart(EnemyFactory factory){
        return List.of(); //asteroid will override
    }

    public void wrap(){
        //fix for wrap affecting bullet
        if(this.willWrap()){
            if(x<0){
            x+=GamePanel.WIDTH;
        }
        else if(x>GamePanel.WIDTH){
            x-=GamePanel.WIDTH;
        }
        if(y<0){
            y+=GamePanel.HEIGHT;
        }
        else if(y>GamePanel.HEIGHT){
            y-=GamePanel.HEIGHT;
        }
        }
    }

    //overwritten by ufo, otherwise enemies won't shoot at you
    public List<Bullet> fireAt(Entity target,EntityFactory factory){
        return List.of();
    }

    public List<Bullet> shoot(EntityFactory factory){
        return fireStrategy.fire(this,factory);
    }

    public void setFireStrategy(FireStrategy strategy){
        this.fireStrategy=strategy;
        refreshTint();
    }

    public boolean collidesWith(Entity other){
        return hitBox.intersects(other.hitBox);
    }

    public abstract boolean willWrap();

    public static class Builder{
        private boolean isClone;
        private double x=GamePanel.WIDTH/2.0;
        private double y=GamePanel.HEIGHT/2.0;
        private double theta=0,dx=0,dy=0,dtheta=0;
        private double radius=-1; //default will use sprites size
        private String path="/sprites/Null.png";
        private int size=30;

        public Builder position(double x,double y){
            this.x=x;
            this.y=y;
            return this;
        }

        public Builder heading(double theta){
            this.theta=theta;
            return this;
        }

        public Builder velocity(double dx,double dy){
            this.dx=dx;
            this.dy=dy;
            return this;
        }

        public Builder spin(double dtheta){
            this.dtheta=dtheta;
            return this;
        }

        public Builder launch(double theta,double speed){
            this.theta=theta;
            this.dx=speed*Math.cos(theta);
            this.dy=speed*Math.sin(theta);
            return this;
        }

        public Builder radius(double radius){
            this.radius=radius;
            return this;
        }

        public Builder sprite(String path){
            this.path=path;
            return this;
        }

        public Builder size(int size){
            this.size=size;
            return this;
        }

        public Builder setClone(){
            this.isClone=true;
            return this;
        }
    }
}

