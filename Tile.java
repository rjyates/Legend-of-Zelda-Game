//Regan Yates 3/31/23 Assignment5-adding pots and boomerangs

import java.awt.image.BufferedImage;
import java.awt.Graphics;

public class Tile extends Sprite
{
    static BufferedImage image;

    Tile(int x, int y)
    {
        this.x = x;
        this.y = y;
        this.w = 50;
        this.h = 50;
        
        if(image == null)
        {
            image = View.loadImage("tile.jpg");

        }
    }

    public Tile(Json ob)
    {
        x = (int)ob.getLong("x");
        y = (int)ob.getLong("y");
        w = 50;
        h = 50;
        if(image == null)
        {
            image = View.loadImage("tile.jpg");
        }
    }

    boolean amIClickingOnYou(int mousex, int mousey)
    {
        if(mousex>=x && mousex<x+w && mousey>=y && mousey<y+h)
            {
                return true;
            }
        return false;
    }

    @Override
    Json marshal()
    {
        Json ob = Json.newObject();
        ob.add("x", x);
        ob.add("y", y);
        ob.add("w", w);
        ob.add("h", h);
        return ob;
    }

    @Override
    public void update()
    {

    }

    @Override
    public void draw(Graphics g, int scrollPosX, int scrollPosY)
    {
        g.drawImage(image, x - scrollPosX, y - scrollPosY, w, h, null);
    }

    @Override
    boolean isLink()
    {
        return false;
    }

    @Override
    boolean isTile()
    {
        return true;
    }

    @Override
    boolean isPot()
    {
        return false;
    }
    
    @Override
    boolean isBoomerang()
    {
        return false;
    }

    @Override
    public String toString()
    {
        return "Tile (x,y) = (" + x + ", " + y + "), width = " + w + ", height = " + h;
    }
}
