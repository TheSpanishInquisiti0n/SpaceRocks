package spacerocks.entities;

import java.util.Random;

public class Asteroid extends Enemy {
    public static final String SPRITE="/sprites/Asteroid.png";
    public static final int SIZE=48;

    public Asteroid(Builder b, Random random){
        super(b,random); 
    }
}
