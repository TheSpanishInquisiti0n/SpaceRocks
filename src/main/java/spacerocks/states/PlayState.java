package spacerocks.states;

import java.awt.Graphics2D;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.List;

import spacerocks.GameContext;
import spacerocks.entities.Bullet;
import spacerocks.entities.Entity;
import spacerocks.entities.EntityFactory;
import spacerocks.entities.Player;

//this is the class we might put a builder on if we hate ourselves
public class PlayState implements GameState {
    private final GameContext game;
    private final EntityFactory factory;
    private final Player player;
    private final List<Entity> entities;
    private final List<Entity> spawned;//for stuff added between frames
    private int score=0;

    //for keys
    private boolean  up, left, right,shooting;
    private static final boolean SHOW_HITBOXES=true;


    public PlayState(GameContext game, EntityFactory factory){
        this.game = game;
        this.factory = factory;
        //not final, just for testing as we work through this
        player = new Player();
        entities = new ArrayList<>();
        spawned=new ArrayList<>();
        for(int i=0;i<4;i++){//still temporary
            entities.add(factory.createAsteroid());
        }
        entities.add(factory.createUfo());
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
        }
        player.update();
        checkCollisons();
        if(!player.isAlive()){
            game.setState(new GameOverState(game,score));
            return;
        }
        entities.addAll(spawned);
        spawned.clear();
        entities.removeIf(entity->!entity.isAlive());
    }

    private void checkCollisons(){
        for(Entity entity:entities){
            //bullet collision
            if(entity instanceof Bullet bullet&&bullet.isAlive()){
                checkBullet(bullet);
            }
        }
        //non-bullet collision
        for(Entity entity:entities){
            if(entity.canBeHit()&&entity.isAlive()&&player.collidesWith(entity)){
                player.takeHit();
                entity.takeHit();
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
        if(SHOW_HITBOXES){
            player.getHitBox().draw(g);
            for(Entity entity:entities){
                entity.getHitBox().draw(g);
            }
        }
    }

    @Override
    public void keyPressed(int keyCode){
        switch(keyCode){
            case KeyEvent.VK_W -> up = true;
            case KeyEvent.VK_A -> left = true;
            case KeyEvent.VK_D -> right = true;
            case KeyEvent.VK_SPACE->shooting=true;
            case KeyEvent.VK_ESCAPE->game.setState(new PauseState(game, this));
        }
    }

    @Override
    public void keyReleased(int keyCode){
        switch(keyCode){
            case KeyEvent.VK_W -> up = false;
            case KeyEvent.VK_A -> left = false;
            case KeyEvent.VK_D -> right = false;
            case KeyEvent.VK_SPACE->shooting=false;
        }
    }
}
