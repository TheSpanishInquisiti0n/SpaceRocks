package spacerocks.entities;

import java.awt.Color; //for showing hitboxes during development
import java.awt.Graphics2D;

public class HitBox{
    private final Entity entity;
    private final double radius;


    protected HitBox(Entity entity, double radius){
        this.entity = entity;
        this.radius = radius;
    }

    public double getRadius(){
        return radius;
    }

    public boolean intersects(HitBox other){
        double distX = entity.getX() - other.entity.getX();
        double distY = entity.getY() - other.entity.getY();
        double radii = radius + other.radius;
        return distX*distX+distY*distY <= radii*radii;
    }

    public void draw(Graphics2D g){
        int r=(int)Math.round(radius);
        g.setColor(Color.RED);
        g.drawOval((int)Math.round(entity.getX())-r, (int)Math.round(entity.getY())-r, 2*r, 2*r);
    }
}