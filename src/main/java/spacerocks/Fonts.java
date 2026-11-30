//helper class for loading the font
package spacerocks;

import java.awt.Font;
import java.awt.FontFormatException;
import java.awt.FontMetrics;
import java.awt.Graphics2D;
import java.io.IOException;
import java.io.InputStream;

public class Fonts{
    public static final Font HYPERSPACE = load("/fonts/Hyperspace.otf");
    public static final Font HYPERSPACE_BOLD = load("/fonts/Hyperspace Bold.otf");

    public static void drawCentered(Graphics2D g, String text, int y){
        FontMetrics metrics=g.getFontMetrics();
        int x=(GamePanel.WIDTH-metrics.stringWidth(text))/2;
        g.drawString(text, x, y);
    }

    private static Font load(String path){
        try(InputStream in = Fonts.class.getResourceAsStream(path)){
            assert in != null;
            return Font.createFont(Font.TRUETYPE_FONT, in);
        }
        catch(IOException | FontFormatException | NullPointerException e){
            System.err.println("Couldn't load font "+path+", using Monospaced");
            return new Font("Monospaced", Font.PLAIN, 12);
        }
    }
}