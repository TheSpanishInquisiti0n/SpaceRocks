package spacerocks.entities;

import java.util.List;

public interface FireStrategy{
    List<Bullet> fire(Entity shooter, EntityFactory factory);
}