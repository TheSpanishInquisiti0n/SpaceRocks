//will be the catch all for generating everything on the screen
package spacerocks.entities;

import java.util.Random;

import spacerocks.GamePanel;

public class EntityFactory {
    public static final int MARGIN=40;//min pixels away from edge
    private final Random random;

    public EntityFactory(Random random){
        this.random = random;
    }

    public Random getRandom(){
        return random;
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
    public PowerUp createPowerUp(PowerEffect effect){
        return new PowerUp(new Entity.Builder()
            .sprite(PowerUp.SPRITE)
            .size(PowerUp.SIZE)
            .position(randomX(random),randomY(random)),
            effect);
    }

    public PowerEffect randomDrop(){
        return switch(random.nextInt(3)){
            case 0->new ShieldEffect();
            case 1->new TripleShotEffect();
            default->new TeleportEffect(random);
        };
    }

    public static double randomX(Random random){
        return MARGIN+random.nextDouble(GamePanel.WIDTH-2*MARGIN);
    }

    public static double randomY(Random random){
        return MARGIN+random.nextDouble(GamePanel.HEIGHT-2*MARGIN);
    }

    public Bullet createBullet(Entity owner, double heading){
        double tipX=owner.getX()+Math.cos(heading)*owner.getHitBox().getRadius();
        double tipY=owner.getY()+Math.sin(heading)*owner.getHitBox().getRadius();
        return new Bullet(new Entity.Builder()
                .sprite(Bullet.SPRITE)
                .size(Bullet.SIZE)
                .position(tipX, tipY)
                .heading(heading)
                .velocity(owner.getDx()+Bullet.SPEED*Math.cos(heading),
                        owner.getDy()+Bullet.SPEED*Math.sin(heading)),
        owner); 
    }

    private Entity.Builder enemyBuilder(String path,int size){
        double x,y;
        if(random.nextBoolean()){//left vs right edge
            x=random.nextBoolean()?0:GamePanel.WIDTH;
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
                .launch(random.nextDouble(2*Math.PI),Enemy.VELOCITY);
    }
}
