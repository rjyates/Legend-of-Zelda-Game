//Regan Yates 3/31/23 Assignment 5 - adding pots and boomerangs
import java.awt.image.BufferedImage;
import java.awt.Graphics;

public class Pot extends Sprite 
{
    
    BufferedImage pot_image;
    BufferedImage broken_pot_image;
    boolean smashPot = false;
    int smashCounter = 0;
    int px, py;
    boolean rightPush = false;
    boolean leftPush = false;
    boolean frontPush = false;
    boolean backPush = false;
    boolean potCollision = false;

    Pot(int x, int y)
    {
        this.x = x;
        this.y = y;
        this.w = 35;
        this.h = 35;
        if(pot_image == null)
        {
            pot_image = View.loadImage("pot.png");
        }
        
        broken_pot_image = View.loadImage("pot_broken.png");
        
    }

    public Pot(Json ob)
    {
        x = (int)ob.getLong("x");
        y = (int)ob.getLong("y");
        w = 35;
        h = 35;
        if(pot_image == null)
        {
            pot_image = View.loadImage("pot.png");
        }
        
        broken_pot_image = View.loadImage("pot_broken.png");
        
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

    public void getOutOfSprite(Sprite t)
    {
        if(x+w>=t.x && x+w<=t.x)
            x = t.x - w;
        if(x<=t.x+t.h && x>=t.x+t.w)
            x = t.x + t.w;
        if(y+h<=t.y)
            y = t.y - h;
        if(y>=t.y+t.h)
            y = t.y + t.h;
    }

    @Override
    public void update()
    {
        if(smashPot)
        {
            smashCounter++;
            rightPush = false;
            leftPush = false;
            frontPush = false;
            backPush = false;
        }  
        
        if(rightPush)
        {
            x+=8;
        }
        if(leftPush)
        {
            x-=8;
        }
        if(frontPush)
        {
            y+=8;
        }
        if(backPush)
        {
            y-=8;
        }
        
    }

    @Override 
    public void draw(Graphics g, int scrollPosX, int scrollPosY)
    {
        if(smashPot == false)
            g.drawImage(pot_image, x - scrollPosX, y - scrollPosY, w, h, null);
        if(smashPot == true)
            g.drawImage(broken_pot_image, x - scrollPosX, y - scrollPosY, w, h, null);
 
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
        return true;
    }
    
    @Override
    boolean isBoomerang()
    {
        return false;
    }
    
    @Override
    public String toString()
    {
        return "Pot (x,y) = (" + x + ", " + y + "), width = " + w + ", height = " + h;
    }
}
