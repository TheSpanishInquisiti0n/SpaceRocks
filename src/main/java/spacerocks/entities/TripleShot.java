package spacerocks.entities;

import java.util.List;

public class TripleShot implements FireStrategy{
    public static final double SPREAD=Math.toRadians(25); //25 degrees on each side from heading

    @Override
    public List<Bullet> fire(Entity shooter,EntityFactory factory){
        double heading=shooter.getTheta();
        return List.of(
            factory.createBullet(shooter,heading),
            factory.createBullet(shooter,heading-SPREAD),
            factory.createBullet(shooter,heading+SPREAD));
    }
}