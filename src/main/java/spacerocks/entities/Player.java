package spacerocks.entities;

import java.awt.Graphics2D;
import java.util.List;

import spacerocks.SpaceRocks;

public class Player extends Entity {
    //added per tick
    private static double TURN_SPEED = 0.08;
    private static double THRUST = 0.5;
    private static double FRICTION = 0.99; //so things take a second to slow down
    public static final String SPRITE="/sprites/Player_new.png";
    public static final String THRUST_SPRITE="/sprites/PlayerThrust.png";
    private final Sprite thrustSprite;
    private boolean flameOn=false;
    public static final int SIZE=26;//includes flame space so no issues resizing
    public static final int FIRE_DELAY=15;//frames
    private int cooldown=0;
    public static final int GRACE_FRAMES=SpaceRocks.FPS;//1 second
    private int grace=0;
    public static final int TRIPLE_SHOT_FRAMES=30*SpaceRocks.FPS;
    private int tripleShotLeft=0;
    
    public Player(){
        this(new Builder().sprite(SPRITE).size(SIZE).radius(8));
    }

    public Player(Builder b){
        super(b);
        thrustSprite=new Sprite(THRUST_SPRITE,SIZE);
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
    public void setFireStrategy(FireStrategy strategy){
        super.setFireStrategy(strategy);
        tripleShotLeft=strategy instanceof TripleShot?TRIPLE_SHOT_FRAMES:0;
    }

    public int getTripleShotSeconds(){
        return (tripleShotLeft+SpaceRocks.FPS-1)/SpaceRocks.FPS;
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
        if(tripleShotLeft>0){//timer for triple shot because that shit overpowered
            tripleShotLeft--;
            if(tripleShotLeft==0){
                setFireStrategy(new SingleShot());
            }
        }
        super.update();
    }
    @Override
    public void draw(Graphics2D g){
        //blinks when invulnerable
        if(grace>0&&(grace/5)%2==0){
            return;
        }
        if(flameOn){
            thrustSprite.draw(g, x, y, theta);
        }
        else{
            sprite.draw(g,x,y,theta);
        }
    }

    @Override
    public boolean canBeHit(){
        return true;
    }

    @Override 
    public boolean willWrap(){
        return true;
    }

    public void setThrusting(boolean on){
        flameOn=on;
    }

    @Override
    protected void refreshTint(){
        super.refreshTint();
        thrustSprite.setTint(currentTint());
    }
}
