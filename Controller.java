//Regan Yates 3/31/23 Assignment5-adding pots and boomerangs

import java.awt.event.MouseListener;
import java.awt.event.MouseEvent;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.event.KeyListener;
import java.awt.event.KeyEvent;

class Controller implements ActionListener, MouseListener, KeyListener
{
	View view;
	Model model;
	boolean keyLeft;
	boolean keyRight;
	boolean keyUp;
	boolean keyDown;
	boolean goneUp = false;
	boolean goneDown = false;
	boolean goneRight = false;
	boolean goneLeft = false;
	boolean editMode = false;
	boolean playMode = false;
	boolean potMode = false;
	boolean tileMode = false;
	boolean throwBoomerang = false;

	Controller(Model m)
	{
		model = m;
	}

	public void actionPerformed(ActionEvent e){}

	void setView(View v)
	{
		view = v;
	}

	public void mousePressed(MouseEvent e)
	{
		int x = e.getX() - (e.getX() % 50);
		int y = e.getY() - (e.getY() % 50);
		if(editMode)
		{
			if(potMode)
			{
				tileMode = false;
				model.addPot(e.getX() + view.scrollPosX, e.getY() + view.scrollPosY);

			}
			if(tileMode)
			{
				potMode = false;
				model.addTile(x + view.scrollPosX, y + view.scrollPosY);
			}
		}
	}

	public void mouseReleased(MouseEvent e) {    }
	public void mouseEntered(MouseEvent e) {    }
	public void mouseExited(MouseEvent e) {    }
	public void mouseClicked(MouseEvent e) 
	{    
		// if(e.getY() < 100)
		// {
		// 	System.out.println("break here");
		// }
	}

	public void keyPressed(KeyEvent e)
	{
		switch(e.getKeyCode())
		{
			case KeyEvent.VK_RIGHT: keyRight = true; break;
			case KeyEvent.VK_LEFT: keyLeft = true; break;
			case KeyEvent.VK_UP: keyUp = true; break;
			case KeyEvent.VK_DOWN: keyDown = true; break;
		}
	}

	public void keyReleased(KeyEvent e)
	{
		switch(e.getKeyCode())
		{
			case KeyEvent.VK_RIGHT: 
			{
				keyRight = false; 
				break;
			}
			case KeyEvent.VK_LEFT: 
			{
				keyLeft = false; 
				break;
			}
			case KeyEvent.VK_UP: keyUp = false; break;
			case KeyEvent.VK_DOWN: keyDown = false; break;
			
			case KeyEvent.VK_ESCAPE: System.exit(0);
			case KeyEvent.VK_CONTROL: 
			{
				throwBoomerang = true;
				model.addBoomerang(model.link.x, model.link.y);
				break;
			}
		}
		char c = Character.toLowerCase(e.getKeyChar());
		if(c == 'q')
		{
			System.exit(0);
		}
		if(c == 's')
		{
			//save json 
			Json saveObject = model.marshal();
			saveObject.save("Map.json");
			System.out.println("File is saved");
		}
		if(c == 'l')
		{
			//load json
			Json j = Json.load("Map.json");
			model.unmarshal(j);
			System.out.println("File is loaded");
		}
		if(c == 'e')
		{
			potMode = false;
			editMode = !editMode;
			tileMode = true;
			

			if(editMode == true)
			{
				view.printOnScreen = true;
				System.out.println("edit mode");
			}

			if(!editMode)
			{
				view.printOnScreen = false;
				potMode = false;
				view.printOnScreenPot = false;
				System.out.println("edit mode off");
			}

		}
		if(c == 'p' && editMode == true)
		{
			potMode = !potMode;
			tileMode = false;

			if(potMode == true)
			{
				view.printOnScreenPot = true;
				view.printOnScreen = false;
				System.out.println("pot mode");
			}
			if(!potMode)
			{
				view.printOnScreenPot = false;
				view.printOnScreen = true;
				System.out.println("pot mode off");
				tileMode = true;
			}
		}		
	}

	public void keyTyped(KeyEvent e){}

	void update()
	{
		model.link.setPreviousPosition();
		if(keyRight) 
		{
			model.link.rightFacing = true;
			model.link.leftFacing = false;
			model.link.backFacing = false;
			model.link.frontFacing = false;

			model.link.x += model.link.speed;
			model.link.changeImageState();

			if(model.link.y >= 600 && model.link.y <= 670 && model.link.x >= -30 && model.link.x <= 0 && goneRight == false)
			{
				view.scrollPosX += 500;
				goneLeft = false;
				goneRight = true;
			}
			if(model.link.x >= -28 && model.link.x <= 0 && model.link.y >= 50 && model.link.y <= 65 && goneRight == false)
			{
				view.scrollPosX += 500;
				goneLeft = false;
				goneRight = true;
			}

		}
		if(keyLeft) 
		{
			model.link.leftFacing = true;
			model.link.backFacing = false;
			model.link.frontFacing = false;
			model.link.rightFacing = false;

			model.link.x -= model.link.speed;
			model.link.changeImageState();

			if(model.link.y >= 600 && model.link.y <= 670 && model.link.x <= -26 && goneLeft == false)
			{
				view.scrollPosX -= 500;
				goneLeft = true;
				goneRight = false;
			}
			if(model.link.x <= -28 && model.link.y >= 50 && model.link.y <= 65 && goneLeft == false)
			{
				view.scrollPosX -= 500;
				goneLeft = true;
				goneRight = false;
			}

		}
		if(keyDown) 
		{
			model.link.frontFacing = true;
			model.link.leftFacing = false;
			model.link.backFacing = false;
			model.link.rightFacing = false;

			model.link.y += model.link.speed;
			model.link.changeImageState();

			if(model.link.y >= 437 && model.link.x > 347 && model.link.x < 377 && goneDown == false)
			{
				view.scrollPosY += 500;
				goneDown = true;
				goneUp = false;
			}
			if(model.link.y >= 437 && model.link.x < -254 && model.link.x > -315 && goneDown == false)
			{
				view.scrollPosY += 500;
				goneDown = true;
				goneUp = false;
			}
		}
		if(keyUp) 
		{
			model.link.backFacing = true;
			model.link.leftFacing = false;
			model.link.frontFacing = false;
			model.link.rightFacing = false;

			model.link.y -= model.link.speed;
			model.link.changeImageState();

			if(model.link.y <= 457 && model.link.y > 450 && model.link.x > 347 && model.link.x < 377 && goneUp == false)
			{
				view.scrollPosY -= 500;
				goneDown = false;
				goneUp = true;
			}
			if(model.link.y <= 460 && model.link.y > 450 && model.link.x < -280 && model.link.x > -300 && goneUp == false)
			{
				view.scrollPosY -= 500;
				goneDown = false;
				goneUp = true;
			}
		}

	}
}
