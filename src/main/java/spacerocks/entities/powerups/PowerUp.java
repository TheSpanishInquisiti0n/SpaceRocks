package spacerocks.entities.powerups;

import spacerocks.entities.Entity;

import java.awt.Graphics2D;

public class PowerUp extends Entity {
    public static final String SPRITE="/sprites/PowerUp.png";
    public static final int SIZE=22;
    public static final int POINTS=20;
    
    private final PowerEffect powerEffect;

    public PowerUp(Builder b,PowerEffect effect){
        super(b);
        this.powerEffect=effect;
        refreshTint();
    }

    @Override
    protected void refreshTint(){
        sprite.setTint(powerEffect.getColor());
    }

    @Override
    public boolean willWrap(){
        return true;
    }

    @Override
    public void draw(Graphics2D g){
        sprite.draw(g, x, y, theta);
    }

    public void doPower(Entity e, PowerupContext ctx){
        powerEffect.apply(e, ctx);
        kill();
    }

    public PowerEffect getEffect(){
        return powerEffect;
    }
}
