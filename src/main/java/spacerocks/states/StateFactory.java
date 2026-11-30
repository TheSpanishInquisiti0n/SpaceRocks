package spacerocks.states;

import spacerocks.GameContext;
import spacerocks.entities.EntityFactory;
import spacerocks.entities.enemies.EnemyFactory;
import spacerocks.entities.powerups.PowerupFactory;

public class StateFactory {
    private final EnemyFactory enemyFactory;
    private final PowerupFactory powerupFactory;
    private final EntityFactory entityFactory;
    private final GameContext game;

    public StateFactory(GameContext game, EntityFactory entityFactory, EnemyFactory enemyFactory, PowerupFactory powerupFactory){
        this.game = game;
        this.entityFactory = entityFactory;
        this.enemyFactory = enemyFactory;
        this.powerupFactory = powerupFactory;
    }

    public GameState createControlsState() {
        return new ControlsState(game);
    }

    public GameState createGameOverState() {
        // this still feels hacky but it avoids ever creating an invalid object
        int score = 0;
        if (game.getState() instanceof PlayState) {
            score =  ((PlayState)game.getState()).getScore();
        }
        return new GameOverState(game, score);
    }

    public GameState createPauseState(GameState inner) {
        return new PauseState(game, inner);
    }

    public GameState createPlayState() {
        return new PlayState(game, entityFactory, enemyFactory, powerupFactory);
    }

    public GameState createTitleState() {
        return new TitleState(game);
    }

    public GameState createState(String state) {
        return switch (state) {
            case "play" -> createPlayState();
            case "title" -> createTitleState();
            case "controls" -> createControlsState();
            case "gameover" -> createGameOverState();
            default -> null;
        };
    }
}
