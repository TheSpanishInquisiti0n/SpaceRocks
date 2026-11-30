package spacerocks.entities.powerups;

import spacerocks.entities.Entity;
import spacerocks.entities.TripleShot;

import java.awt.Color;

public class TripleShotEffect implements PowerEffect {
    public static final Color COLOR=new Color(255,80,80);// #ff5050

    @Override 
    public void apply(Entity e){
        e.setFireStrategy(new TripleShot());
    }

    @Override 
    public Color getColor(){
        return COLOR;
    }
}