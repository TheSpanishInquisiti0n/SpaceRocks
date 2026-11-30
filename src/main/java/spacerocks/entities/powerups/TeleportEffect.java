package spacerocks.entities.powerups;

import spacerocks.entities.Entity;
import spacerocks.entities.EntityFactory;

import java.awt.Color;
import java.util.Random;

public class TeleportEffect implements PowerEffect {
    public static final Color COLOR=new Color(200,120,255);// #c878ff
    private final double x;
    private final double y;

    public TeleportEffect(double x, double y) {
        this.x = x;
        this.y = y;
    }

    @Override
    public void apply(Entity e){
        e.teleport(x, y);
    }

    @Override
    public Color getColor(){
        return COLOR;
    }
}