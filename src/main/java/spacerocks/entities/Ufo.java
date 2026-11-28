package spacerocks.entities;

import java.util.Random;

public class Ufo extends Enemy {
    public static final String SPRITE="/sprites/Ufo2.png";
    public static final int SIZE=40;
    public static final int POINTS=200;

    public Ufo(Builder b,Random random){
        super(b,random);
    }

    @Override
    public int getPoints(){
        return POINTS;
    }
}
