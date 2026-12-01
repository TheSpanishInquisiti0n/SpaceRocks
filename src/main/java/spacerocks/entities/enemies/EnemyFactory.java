package spacerocks.entities.enemies;

import spacerocks.GamePanel;
import spacerocks.entities.Entity;
import java.util.Random;

public class EnemyFactory {
    private final Random random;

    public EnemyFactory(Random random){
        this.random = random;
    }

    public Asteroid createAsteroid(int layer){
        return new Asteroid(enemyBuilder(Asteroid.SPRITE, Asteroid.BASE_SIZE << layer), random, layer);
    }

    public Asteroid createChildAsteroid(Asteroid parent,double heading){
        double speed = Math.hypot(parent.getDx(),parent.getDy());
        int layer = parent.getLayer() - 1;
        Asteroid child=new Asteroid(new Entity.Builder()
                .sprite(Asteroid.SPRITE)
                .size(Asteroid.BASE_SIZE << layer)
                .position(parent.getX(), parent.getY())
                .launch(heading,speed),
                random, layer);
        child.inheritEffects(parent);
        return child;
    }

    public Asteroid cloneAsteroid(Asteroid parent){
        double speed = Math.hypot(parent.getDx(),parent.getDy());
        int layer = parent.getLayer();
        double heading = parent.getTheta();
        Asteroid child = new Asteroid(new Entity.Builder()
                .sprite(Asteroid.SPRITE)
                .size(Asteroid.BASE_SIZE << layer)
                .position(random.nextDouble(GamePanel.WIDTH), random.nextDouble(GamePanel.HEIGHT))
                .setClone()
                .launch(heading, speed),
                random, layer);
        child.inheritEffects(parent);
        return child;
    }

    public Ufo createUfo(){
        return new Ufo(enemyBuilder(Ufo.SPRITE,Ufo.SIZE),random);
    }

    public Ufo cloneUfo(Ufo parent){
        double heading = parent.getTheta();
        Ufo clone = new Ufo(enemyBuilder(Ufo.SPRITE, Ufo.SIZE)
                .setClone()
                .launch(heading, Enemy.VELOCITY)
                , random);
        clone.inheritEffects(parent);
        return clone;
    }

    private Entity.Builder enemyBuilder(String path,int size){
        double x,y;
        if(random.nextBoolean()){//left vs right edge
            x=random.nextBoolean()?0: GamePanel.WIDTH;
            y=random.nextDouble(GamePanel.HEIGHT);
        }
        else{//top vs bottom
            x=random.nextDouble(GamePanel.WIDTH);
            y=random.nextBoolean()?0:GamePanel.HEIGHT;
        }
        return new Entity.Builder()
                .sprite(path)
                .position(x, y)
                .size(size)
                .launch(random.nextDouble(2*Math.PI), Enemy.VELOCITY);
    }
}
