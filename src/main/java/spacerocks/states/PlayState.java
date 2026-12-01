package spacerocks.states;

import java.awt.Color;
import java.awt.Graphics2D;
import java.util.ArrayList;
import java.util.List;

import spacerocks.Fonts;
import spacerocks.GameContext;
import spacerocks.SpaceRocks;
import spacerocks.entities.Bullet;
import spacerocks.entities.enemies.Enemy;
import spacerocks.entities.Entity;
import spacerocks.entities.EntityFactory;
import spacerocks.entities.Player;
import spacerocks.entities.powerups.PowerUp;
import spacerocks.entities.powerups.PowerupContext;
import spacerocks.entities.powerups.PowerupFactory;
import spacerocks.entities.powerups.TripleShotEffect;
import spacerocks.entities.enemies.EnemyFactory;
import spacerocks.gamepad.Gamepad;
import spacerocks.gamepad.Key;

//this is the class we might put a builder on if we hate ourselves
public class PlayState implements GameState {
    private final GameContext game;
    private final EntityFactory factory;
    private final EnemyFactory enemyFactory;
    private final Player player;
    private final List<Entity> entities;
    private final List<Entity> spawned;//for stuff added between frames
    private final Spawner spawner;
    private final PowerupContext powerupContext = new PowerupContext(this);
    private int score=0;
    private int frames=0;
    //edge case if you survive for 1.14 years straight the game will overflow
    //I would really love to see you fucking try

    //for keys
    private boolean  up, left, right,shooting;
    private static final boolean SHOW_HITBOXES=false;//for debug


    public PlayState(GameContext game, EntityFactory factory, EnemyFactory enemyFactory, PowerupFactory powerupFactory){
        this.game = game;
        this.factory = factory;
        this.enemyFactory = enemyFactory;
        player = new Player();
        entities = new ArrayList<>();
        spawned=new ArrayList<>();
        spawner=new Spawner(enemyFactory, powerupFactory);
    }

    @Override 
    public void update(){
        if(left){
            player.rotateLeft();
        }
        if(right){
            player.rotateRight();
        }
        if(up){
            player.thrust();
        }
        if(shooting){
            spawned.addAll(player.tryShoot(factory));
        }
        for(Entity entity:entities){
            entity.update();
            spawned.addAll(entity.fireAt(player,factory));
        }
        player.update();
        checkCollisions();
        if(!player.isAlive()){
            game.setState("gameover");
            return;
        }
        frames++;
        if(frames%SpaceRocks.FPS==0){
            score++;
        }
        for(Entity entity:entities){
            if(!entity.isAlive()){
                spawned.addAll(entity.breakApart(enemyFactory));
            }
        }
        entities.removeIf(entity->!entity.isAlive());
        entities.addAll(spawned);
        spawned.clear();
        entities.addAll(spawner.update(frames,countEnemies(),player));
    }

    private int countEnemies(){
        int count=0;
        for(Entity entity:entities){
            if(entity instanceof Enemy){
                count++;
            }
        }
        return count;
    }

    private void checkCollisions(){
        for(Entity entity:entities){
            //bullet collision
            if(entity instanceof Bullet bullet&&bullet.isAlive()){
                checkBullet(bullet);
            }
            if(entity instanceof PowerUp powerup&&powerup.isAlive()){
                checkPowerUp(powerup);
            }
        }
        //non-bullet collision
        for(Entity entity:entities){
            if(!player.isInvulnerable()&&entity.canBeHit()&&entity.isAlive()&&player.collidesWith(entity)){
                player.takeHit();
                entity.takeHit();
            }
        }
    }

    private void checkPowerUp(PowerUp powerUp){
        if(powerUp.collidesWith(player)){
            powerUp.doPower(player, powerupContext);
            score+=PowerUp.POINTS;
            return;
        }
        for(Entity entity:entities){
            if(entity.canBeHit()&&entity.isAlive()&&powerUp.collidesWith(entity)){
                powerUp.doPower(entity, powerupContext);
                return;
            }
        }
    }

    private void checkBullet(Bullet bullet){
        if(bullet.getOwner()!=player&&bullet.collidesWith(player)){
            bullet.kill();
            player.takeHit();
            return;
        }
        for(Entity target:entities){
            if(target!=bullet.getOwner()&&target.canBeHit()&&target.isAlive()&&bullet.collidesWith(target)){
                bullet.kill();
                target.takeHit();
                if(bullet.getOwner()==player&&!target.isAlive()){
                    score+=target.getPoints();
                }
                return;
            }
        }
    }
    
    @Override 
    public void draw(Graphics2D g){
        player.draw(g);
        for(Entity entity:entities){
            entity.draw(g);
        }
        g.setColor(Color.WHITE);
        g.setFont(Fonts.HYPERSPACE.deriveFont(20f));
        g.drawString("Score: "+score, 10, 25);
        if(player.getTripleShotSeconds()>0){
            g.setColor(TripleShotEffect.COLOR);
            g.drawString("Triple shot: "+player.getTripleShotSeconds(),10,50);
        }
        if(SHOW_HITBOXES){
            player.getHitBox().draw(g);
            for(Entity entity:entities){
                entity.getHitBox().draw(g);
            }
        }
    }

    @Override
    public void checkKeys(Gamepad gamepad) {
        up = gamepad.isKeyPressed(Key.UP);
        player.setThrusting(up);
        left = gamepad.isKeyPressed(Key.LEFT);
        right = gamepad.isKeyPressed(Key.RIGHT);
        shooting = gamepad.isKeyPressed(Key.SHOOT);
        if (gamepad.isKeyPressedSingleTrigger(Key.ESCAPE)) {
            game.pause();
        }
    }

    public int getScore(){
        return score;
    }

    public EnemyFactory getEnemyFactory() {
        return enemyFactory;
    }

    public EntityFactory getFactory() {
        return factory;
    }

    public void addEntity(Entity e){
        spawned.add(e);
    }
}
