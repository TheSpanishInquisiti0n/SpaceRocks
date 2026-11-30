package spacerocks.entities.powerups;

import spacerocks.entities.Entity;
import spacerocks.entities.enemies.Enemy;

import java.awt.Color;

public class SpeedEffect implements PowerEffect {
    public static final Color COLOR=new Color(80,255,120); // #50ff78
    public static final double BOOST=1.5;//multiplies speed

    @Override 
    public void apply(Entity e){
        if(e instanceof Enemy){
            e.speedUp(BOOST);
        }
    }

    @Override 
    public Color getColor(){
        return COLOR;
    }
}