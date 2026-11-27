//will be the catch all for generating everything on the screen

package spacerocks.entities;

import java.util.Random;

public class EntityFactory {
    private final Random random;

    public EntityFactory(Random random){
        this.random = random;
    }

    public Asteroid createAsteroid(){
        return new Asteroid(enemyBuilder(Asteroid.SPRITE,Asteroid.SIZE),random);
    }
    public Ufo createUfo(){
        return new Ufo(enemyBuilder(Ufo.SPRITE,Ufo.SIZE),random);
    }
    public PowerUp createPowerUp(PowerEffect effect){
        return new PowerUp(new Entity.Builder().sprite(PowerUp.SPRITE).size(PowerUp.SIZE),effect);
    }

    private Entity.Builder enemyBuilder(String path,int size){
        return new Entity.Builder()
                .sprite(path)
                .size(size)
                .launch(random.nextDouble(2*Math.PI),Enemy.VELOCITY);
    }
}
