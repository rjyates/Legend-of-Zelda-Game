//Regan Yates 3/31/23 Assignment 5- adding pots and boomerangs
import java.awt.image.BufferedImage;
import java.awt.Graphics;

public class Boomerang extends Sprite
{
    BufferedImage boomerang_image;
    boolean rightThrow = false;
    boolean leftThrow = false;
    boolean backThrow = false;
    boolean frontThrow = false;
    boolean disappear = false;
    int disappearCounter;

    Boomerang(int x, int y)
    {
        this.x = x;
        this.y = y;
        this.w = 30;
        this.h = 30;
        if(boomerang_image == null)
        {
            boomerang_image = View.loadImage("boomerang1.png");
        }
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
       
        if(rightThrow)
        {
            x += 20;
        }
        if(leftThrow)
        {
            x -= 20;
        }
        if(frontThrow)
        {
            y += 20;
        }
        if(backThrow)
        {
            y -= 20;
        }
        
    }

    @Override 
    public void draw(Graphics g, int scrollPosX, int scrollPosY)
    {
        g.drawImage(boomerang_image, x - scrollPosX, y - scrollPosY, w, h, null);
    }

    @Override
    boolean isLink()
    {
        return false;
    }

    @Override
    boolean isTile()
    {
        return false;
    }

    @Override
    boolean isPot()
    {
        return false;
    }
    
    @Override
    boolean isBoomerang()
    {
        return true;
    }
    
    @Override
    public String toString()
    {
        return "Boomerang (x,y) = (" + x + ", " + y + "), width = " + w + ", height = " + h;
    }
}
