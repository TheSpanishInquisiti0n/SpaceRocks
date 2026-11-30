//will be the catch all for generating everything on the screen
package spacerocks.entities;

import java.util.Random;

public class EntityFactory {
    private final Random random;

    public EntityFactory(Random random){
        this.random = random;
    }

    public Random getRandom(){
        return random;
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
}
