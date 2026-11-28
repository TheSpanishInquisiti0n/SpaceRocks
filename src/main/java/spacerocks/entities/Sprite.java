package spacerocks.entities;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.RenderingHints;
import java.awt.geom.AffineTransform;
import java.awt.image.BufferedImage; //will explain in readme at some point
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;

import javax.imageio.ImageIO;

public class Sprite{
    //I caved, having a sprite class is a good idea
    private static final Map<String, BufferedImage> cache = new HashMap<>();
    private static final Map<String,BufferedImage> scaledCache=new HashMap<>();
    private static final Map<String,BufferedImage> tintCache=new HashMap<>();
    private final String key;
    private final BufferedImage plain;
    private BufferedImage image;
    private final int width, height;

    public Sprite(String path, int size){
        BufferedImage full=cache.computeIfAbsent(path, Sprite::load);
        if(full.getWidth()>=full.getHeight()){
            width=size;
            height=Math.max(1,(int)Math.round(size*(double)full.getHeight()/full.getWidth()));
        }
        else{
            height=size;
            width=Math.max(1,(int)Math.round(size*(double)full.getWidth()/full.getHeight()));
        }
        key=path+"@"+size;
        plain=scaledCache.computeIfAbsent(key, k->scale(full,width,height));
        image=plain;
    }

    private static BufferedImage load(String path){
        try(InputStream in = Sprite.class.getResourceAsStream(path)){
            if(in==null){
                throw new IOException("file not found");
            }
            return trim(ImageIO.read(in));
        } catch(IOException e){
            throw new RuntimeException("Couldn't load sprite " + path, e);
        }
    }

    //cuts off png border
    private static BufferedImage trim(BufferedImage img){
        int minX=img.getWidth(), minY=img.getHeight(),maxX=-1,maxY=-1;
        for(int y=0;y<img.getHeight();y++){
            for(int x=0;x<img.getWidth();x++){
                int alpha=img.getRGB(x, y)>>>24;
                if(alpha>0){
                    minX=Math.min(minX,x);
                    maxX=Math.max(maxX,x);
                    minY=Math.min(minY,y);
                    maxY=Math.max(maxY,y);
                }
            }
        }
        if(maxX<0){
            return img; //nothing to crop
        }
        return img.getSubimage(minX, minY, maxX-minX+1, maxY-minY+1);
    }

    //shrinks the image, had to look a lot of these methods up
    private static BufferedImage scale(BufferedImage src, int w, int h){
        Image smooth=src.getScaledInstance(w, h, Image.SCALE_AREA_AVERAGING);
        BufferedImage out=new BufferedImage(w, h, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g=out.createGraphics();
        g.drawImage(smooth, 0,0,null);
        g.dispose();
        return out;
    }

    public void setTint(Color tint){
        if(tint==null){
            image=plain;
            return;
        }
        image=tintCache.computeIfAbsent(key+"#"+Integer.toHexString(tint.getRGB()), k->tint(plain,tint));
    }

    private static BufferedImage tint(BufferedImage src,Color c){
        BufferedImage out=new BufferedImage(src.getWidth(), src.getHeight(), BufferedImage.TYPE_INT_ARGB);
        for(int y=0;y<src.getHeight();y++){
            for(int x=0;x<src.getWidth();x++){
                int argb=src.getRGB(x, y);
                //bit shift bit shift bit shift
                //argb = adressable red green blue
                int a=argb>>>24;
                int r=((argb>>16)&0xFF)*c.getRed()/255;
                int g=((argb>>8)&0xFF)*c.getGreen()/255;
                int b=(argb&0xFF)*c.getBlue()/255;
                out.setRGB(x, y, (a<<24)|(r<<16)|(g<<8)|b);
            }
        }
        return out;
    }

    public void draw(Graphics2D g, double x, double y, double theta){
        AffineTransform old = g.getTransform();
        g.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
        g.translate(x, y);
        g.rotate(theta);
        g.drawImage(image,-width/2,-height/2,null);
        g.setTransform(old);
    }

    //size on screen
    public int getWidth(){
        return image.getWidth();
    }

    public int getHeight(){
        return image.getHeight();
    }
}