package spacerocks.entities.powerups;

import spacerocks.entities.Entity;

import java.awt.Color;

public class ShieldEffect implements PowerEffect {
    public static final Color COLOR=new Color(80,160,255);// #50a0FF

    @Override 
    public void apply(Entity e){
        e.giveShield();
    }

    @Override 
    public Color getColor(){
        return COLOR;
    }
}
