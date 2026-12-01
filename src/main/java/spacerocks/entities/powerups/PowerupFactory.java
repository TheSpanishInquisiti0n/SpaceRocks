package spacerocks.entities.powerups;

import spacerocks.GamePanel;
import spacerocks.entities.Entity;

import java.util.List;
import java.util.Random;

public class PowerupFactory {
    private final Random random;
    private static final int MARGIN=40;//min pixels away from edge
    private final List<String> powerupTypes = List.of("clone");

    public PowerupFactory(Random random){
        this.random = random;
    }

    public PowerEffect createEffect(String type) {
        return switch (type) {
            case "shield" -> new ShieldEffect();
            case "triple" -> new TripleShotEffect();
            case "teleport" -> new TeleportEffect(randomX(), randomY());
            case "clone" -> new CloneEffect(randomX(), randomY());
            default -> throw new IllegalArgumentException("Unknown powerup type: " + type);
        };
    }

    public PowerUp createPowerUp(PowerEffect effect){
        return new PowerUp(new Entity.Builder()
                .sprite(PowerUp.SPRITE)
                .size(PowerUp.SIZE)
                .position(randomX(),randomY()),
                effect);
    }

    public String randomEffect() {
        return powerupTypes.get(random.nextInt(powerupTypes.size()));
    }

    public PowerUp randomPowerUp() {
        return createPowerUp(createEffect(randomEffect()));
    }
    private double randomX(){
        return MARGIN+random.nextDouble(GamePanel.WIDTH-2*MARGIN);
    }
    private double randomY(){
        return MARGIN+random.nextDouble(GamePanel.HEIGHT-2*MARGIN);
    }
}


