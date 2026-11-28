package spacerocks.entities;

import java.awt.Graphics2D;

public class PowerUp extends Entity{
    public static final String SPRITE="/sprites/PowerUp.png";
    public static final int SIZE=22;
    public static final int POINTS=20;
    
    private final PowerEffect powerEffect;

    PowerUp(Builder b,PowerEffect effect){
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

    public void doPower(Entity e){
        powerEffect.apply(e);
        kill();
    }

    public PowerEffect getEffect(){
        return powerEffect;
    }
}

//gonna do a strategy pattern for this, I'll include
//files for the interface but probably not the subclasses
