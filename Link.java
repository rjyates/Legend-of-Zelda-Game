//Regan Yates 3/31/23 Assignment5-adding pots and boomerangs
import java.awt.image.BufferedImage;
import java.awt.Graphics;

public class Link extends Sprite
{
    int px, py;
    boolean rightFacing = false;
    boolean leftFacing = false;
    boolean frontFacing = true;
    boolean backFacing = false;
    double speed = 8;

    BufferedImage[] Flink_images;
    BufferedImage[] Rlink_images;
    BufferedImage[] Llink_images;
    BufferedImage[] Blink_images;

    int currentImage;

    Link(int x, int y)
    {
        this.x = x;
        this.y = y;
        
        currentImage = 0;

        if(Flink_images == null)
        {
            Flink_images = new BufferedImage[13];
            //front facing
            Flink_images[0] = View.loadImage("images/link01.png");
            Flink_images[1] = View.loadImage("images/link02.png");
            Flink_images[2] = View.loadImage("images/link03.png");
            Flink_images[3] = View.loadImage("images/link04.png");
            Flink_images[4] = View.loadImage("images/link05.png");
            Flink_images[5] = View.loadImage("images/link06.png");
            Flink_images[6] = View.loadImage("images/link07.png");
            Flink_images[7] = View.loadImage("images/link08.png");
            Flink_images[8] = View.loadImage("images/link09.png");
            Flink_images[9] = View.loadImage("images/link10.png");
            Flink_images[10] = View.loadImage("images/link11.png");
            Flink_images[11] = View.loadImage("images/link12.png");
            Flink_images[12] = View.loadImage("images/link13.png");
        }
        if(Llink_images == null)
        {

            Llink_images = new BufferedImage[13];
            //left facing
            Llink_images[0] = View.loadImage("images/link14.png");
            Llink_images[1] = View.loadImage("images/link15.png");
            Llink_images[2] = View.loadImage("images/link16.png");
            Llink_images[3] = View.loadImage("images/link17.png");
            Llink_images[4] = View.loadImage("images/link18.png");
            Llink_images[5] = View.loadImage("images/link19.png");
            Llink_images[6] = View.loadImage("images/link20.png");
            Llink_images[7] = View.loadImage("images/link21.png");
            Llink_images[8] = View.loadImage("images/link22.png");
            Llink_images[9] = View.loadImage("images/link23.png");
            Llink_images[10] = View.loadImage("images/link24.png");
            Llink_images[11] = View.loadImage("images/link25.png");
            Llink_images[12] = View.loadImage("images/link26.png");
        }
        if(Rlink_images == null)
        {
            Rlink_images = new BufferedImage[13];
            //right facing
            Rlink_images[0] = View.loadImage("images/link27.png");
            Rlink_images[1] = View.loadImage("images/link28.png");
            Rlink_images[2] = View.loadImage("images/link29.png");
            Rlink_images[3] = View.loadImage("images/link30.png");
            Rlink_images[4] = View.loadImage("images/link31.png");
            Rlink_images[5] = View.loadImage("images/link32.png");
            Rlink_images[6] = View.loadImage("images/link33.png");
            Rlink_images[7] = View.loadImage("images/link34.png");
            Rlink_images[8] = View.loadImage("images/link35.png");
            Rlink_images[9] = View.loadImage("images/link36.png");
            Rlink_images[10] = View.loadImage("images/link37.png");
            Rlink_images[11] = View.loadImage("images/link38.png");
            Rlink_images[12] = View.loadImage("images/link39.png");
        }
        if(Blink_images == null)
        {
            Blink_images = new BufferedImage[11];
            //back facing
            Blink_images[0] = View.loadImage("images/link40.png");
            Blink_images[1] = View.loadImage("images/link41.png");
            Blink_images[2] = View.loadImage("images/link42.png");
            Blink_images[3] = View.loadImage("images/link43.png");
            Blink_images[4] = View.loadImage("images/link44.png");
            Blink_images[5] = View.loadImage("images/link45.png");
            Blink_images[6] = View.loadImage("images/link46.png");
            Blink_images[7] = View.loadImage("images/link47.png");
            Blink_images[8] = View.loadImage("images/link48.png");
            Blink_images[9] = View.loadImage("images/link49.png");
            Blink_images[10] = View.loadImage("images/link50.png");
        }

        this.h = Flink_images[0].getHeight();
        this.w = Flink_images[0].getWidth();
    }

    public void setPreviousPosition()
    {
        px = x;
        py = y;
    }

    @Override
    public void update()
    {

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

    void changeImageState()
    {
        currentImage++;
        if(currentImage > 10)
        {
            currentImage = 0;
        }
    }

    @Override
    public void draw(Graphics g, int scrollPosX, int scrollPosY)
    {

        if(frontFacing)
            g.drawImage(Flink_images[currentImage], x - scrollPosX, y - scrollPosY, w, h, null);
        if(backFacing)
            g.drawImage(Blink_images[currentImage], x - scrollPosX, y - scrollPosY, w, h, null);
        if(rightFacing)
            g.drawImage(Rlink_images[currentImage], x - scrollPosX, y - scrollPosY, w, h, null);
        if(leftFacing)
            g.drawImage(Llink_images[currentImage], x - scrollPosX, y - scrollPosY, w, h, null);
    }

    public void getOutOfSprite(Sprite t)
    {
        if(x+w>=t.x && px+w<=t.x)
            x = t.x - w;
        if(x<=t.x+t.h && px>=t.x+t.w)
            x = t.x + t.w;
        if(py+h<=t.y)
            y = t.y - h;
        if(py>=t.y+t.h)
            y = t.y + t.h;
    }



    @Override
    boolean isLink()
    {
        return true;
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
        return false;
    }

    @Override
    public String toString()
    {
        return "Link (x,y) = (" + x + ", " + y + "), width = " + w + ", height = " + h;
    }
}

