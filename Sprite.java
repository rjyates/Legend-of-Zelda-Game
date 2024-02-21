//Regan Yates 3/31/23 Assignment5 - adding boomerang and pot
import java.awt.Graphics;

public abstract class Sprite
{
    int x, y, w, h;
    

    public abstract void draw(Graphics g, int scrollPosX, int scrollPosY);
    public abstract void update();
    abstract Json marshal();
    
    boolean isLink()
    {
        return false;
    }

    boolean isTile()
    {
        return false;
    }

    boolean isPot()
    {
        return false;
    }
    
    boolean isBoomerang()
    {
        return false;
    }

    @Override
    public String toString()
    {
        return "Sprite (x,y) = (" + x + ", " + y + "), width = " + w + ", height = " + h;
    }
}