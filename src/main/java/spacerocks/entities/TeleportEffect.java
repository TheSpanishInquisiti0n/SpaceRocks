package spacerocks.entities;

import java.awt.Color;
import java.util.Random;

public class TeleportEffect implements PowerEffect{
    public static final Color COLOR=new Color(200,120,255);// #c878ff
    private final Random random;

    public TeleportEffect(Random random){
        this.random=random;
    }

    @Override
    public void apply(Entity e){
        e.teleport(EntityFactory.randomX(random),EntityFactory.randomY(random));
    }

    @Override
    public Color getColor(){
        return COLOR;
    }
}