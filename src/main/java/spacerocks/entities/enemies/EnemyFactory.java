package spacerocks.entities.enemies;

import spacerocks.GamePanel;
import spacerocks.entities.Entity;
import java.util.Random;

public class EnemyFactory {
    private final Random random;

    public EnemyFactory(Random random){
        this.random = random;
    }

    public Asteroid createAsteroid(){
        return new Asteroid(enemyBuilder(Asteroid.SPRITE,Asteroid.SIZE),random,false);
    }

    public Asteroid createChildAsteroid(Asteroid parent,double heading){
        double speed=Math.hypot(parent.getDx(),parent.getDy());
        Asteroid child=new Asteroid(new Entity.Builder()
                .sprite(Asteroid.SPRITE)
                .size(Asteroid.CHILD_SIZE)
                .position(parent.getX(), parent.getY())
                .launch(heading,speed),
                random,true);
        child.inheritEffects(parent);
        return child;
    }

    public Ufo createUfo(){
        return new Ufo(enemyBuilder(Ufo.SPRITE,Ufo.SIZE),random);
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
