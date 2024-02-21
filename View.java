//Regan Yates 3/31/23 Assignment5-adding pots and boomerangs

import javax.swing.*;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;
import java.io.IOException;
import java.io.File;
import java.awt.Color;
import javax.swing.JComponent;

class View extends JPanel
{
	Model model;
	int scrollPosX;
	int scrollPosY;
	boolean printOnScreen = false;
	boolean printOnScreenPot = false;

	View(Controller c, Model m)
	{
		model = m;
		c.setView(this);
		scrollPosX = 0;
		scrollPosY = 0;
	}

	static BufferedImage loadImage(String filename)
	{
		BufferedImage im = null;
		try{
			im = ImageIO.read(new File(filename));
		} 
		catch(Exception e)
		{
			e.printStackTrace(System.err);
			System.exit(1);
		}
		return im;
	}

	Json marshal()
	{
		Json ob = Json.newObject();
		ob.add("scrollx", scrollPosX);
		ob.add("scrolly", scrollPosY);
		return ob;
	}

	public void paintComponent(Graphics g)
	{
		g.setColor(new Color(128, 255, 255));
		g.fillRect(0, 0, this.getWidth(), this.getHeight());

		model.link.draw(g, scrollPosX, scrollPosY);

		for(int i = 0; i < model.sprites.size(); i++)
		{
			Sprite s = model.sprites.get(i);
			s.draw(g, scrollPosX, scrollPosY);
		}

		if(printOnScreen)
		{
			g.setColor(new Color(255,255,0));
			g.setFont(new Font("default", Font.BOLD, 16));
			g.drawString("Edit Mode On", 350, 450);
		}

		if(printOnScreenPot)
		{
			g.setColor(new Color(255,255,0));
			g.setFont(new Font("default", Font.BOLD, 16));
			g.drawString("Pot Mode On", 350, 450);
		}
	}
}
