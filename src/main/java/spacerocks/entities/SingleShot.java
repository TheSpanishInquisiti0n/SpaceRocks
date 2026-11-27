package spacerocks.entities;

import java.util.List;

public class SingleShot implements FireStrategy{
    @Override 
    public List<Bullet> fire(Entity shooter, EntityFactory factory){
        return List.of(factory.createBullet(shooter, shooter.getTheta()));
    }
}