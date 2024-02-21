//Regan Yates 3/31/23 Assignment5-adding pots and boomerangs
import java.util.ArrayList;
import java.util.Iterator;

class Model
{
	ArrayList<Sprite> sprites;
	Link link;

	Model()
	{
		link = new Link(215,215);
		sprites = new ArrayList<Sprite>();
		sprites.add(link);
	}

	void unmarshal(Json ob)
	{
		sprites = new ArrayList<Sprite>();
		sprites.add(link);
		Json tmpListTiles = ob.get("tiles");
		Json tmpListPots = ob.get("pots");

		for(int i = 0; i < tmpListTiles.size(); i++)
			sprites.add(new Tile(tmpListTiles.get(i)));
		for(int i = 0; i < tmpListPots.size(); i++)
			sprites.add(new Pot(tmpListPots.get(i)));
	}

	Json marshal()
	{
		Json ob = Json.newObject();
		Json tmpListTiles = Json.newList();
		ob.add("tiles", tmpListTiles);
		Json tmpListPots = Json.newList();
		ob.add("pots", tmpListPots);
		for(int i = 0; i < sprites.size(); i++)
		{
			if(sprites.get(i).isTile())
			{
				tmpListTiles.add(((Tile)sprites.get(i)).marshal());
			}
			if(sprites.get(i).isPot())
			{
				tmpListPots.add(((Pot)sprites.get(i)).marshal());
			}
		}
		return ob;
	}

	public void update()
	{
		for(int i = 0; i < sprites.size(); i++)
		{
			sprites.get(i).update();
			if(sprites.get(i).isPot())
			{
				if(((Pot)sprites.get(i)).smashCounter == 10)
				{
					sprites.remove(i);	
					continue;

				}
			}

			for(int j = 0; j < sprites.size(); j++)
			{
				if(isThereACollision(sprites.get(i), sprites.get(j)))
				{
					if(sprites.get(i).isLink()) 
					{
						if(sprites.get(j).isTile()) //link get out of tile
						{
							link.getOutOfSprite(sprites.get(j));
						}
						if(sprites.get(i).isLink()) 
						{
							if(sprites.get(j).isPot()) //link get out of pot*
							{
								link.getOutOfSprite(sprites.get(j));
								
								//pot sliding directions
								if(link.rightFacing == true)
								{
									((Pot)sprites.get(j)).rightPush = true;
								}
								if(link.leftFacing == true)
								{
									((Pot)sprites.get(j)).leftPush = true;
								}
								if(link.frontFacing == true)
								{
									((Pot)sprites.get(j)).frontPush = true;
								}
								if(link.backFacing == true)
								{
									((Pot)sprites.get(j)).backPush = true;
								}
							}
						}
					}
					if(sprites.get(i).isTile())
					{
						if(sprites.get(j).isPot()) //Pot get out of tile and smash*
						{
							((Pot)sprites.get(j)).getOutOfSprite(sprites.get(i));
							((Pot)sprites.get(j)).smashPot = true;	
						}
					}
					if(sprites.get(i).isBoomerang()) 
					{
						if(sprites.get(j).isTile())//remove boomerang if hit tile
						{
							((Boomerang)sprites.get(i)).disappear = true;
						}
						
						if(sprites.get(i).isBoomerang())
						{
							if(sprites.get(j).isPot())//smash pot when hit by boomerang*
							{
								((Pot)sprites.get(j)).smashPot = true;
								((Boomerang)sprites.get(i)).disappear = true;
							}
						}
					}	
				}
			}
			if(sprites.get(i).isBoomerang()) //boomerang throw directions
			{
				if(link.rightFacing == true)
				{
					((Boomerang)sprites.get(i)).rightThrow = true;
				}
				if(link.leftFacing == true)
				{
					((Boomerang)sprites.get(i)).leftThrow = true;
				}
				if(link.frontFacing == true)
				{
					((Boomerang)sprites.get(i)).frontThrow = true;
				}
				if(link.backFacing == true)
				{
					((Boomerang)sprites.get(i)).backThrow = true;
				}
			}

			
			if(sprites.get(i).isBoomerang())
			{
				if (((Boomerang)sprites.get(i)).disappear) //disappear counter for boomerang
				{
					((Boomerang)sprites.get(i)).disappearCounter++;
					if(((Boomerang)sprites.get(i)).disappearCounter == 2)
						sprites.remove(i);
				}
			}
		}	
	}

	public void addTile(int mousex, int mousey)
	{
		boolean foundTile = false;
		Iterator<Sprite> it = sprites.iterator();
		while(it.hasNext())
		{
			Sprite i = it.next();
			if(i.isTile())
			{
				if(((Tile)i).amIClickingOnYou(mousex, mousey) == true)
				{
					foundTile = true;
					it.remove();
				}
			}
		}
		if(!foundTile)
		{
			sprites.add(new Tile(mousex, mousey));
		}
		
	}

	public void addPot(int mousex, int mousey)
	{
		sprites.add(new Pot(mousex,mousey));
	}

	public void addBoomerang(int mousex, int mousey)
	{
		sprites.add(new Boomerang(mousex,mousey));
	}

	boolean isThereACollision(Sprite a, Sprite b)
	{
		if(a.x+a.w < b.x)
		{
			return false;
		}
		if(a.x > b.x+b.w)
		{
			return false;
		}
		if(a.y+a.h < b.y) // assumes bigger is downward
		{
			return false;
		}
		if(a.y > b.y+b.h) // assumes bigger is downward
		{
			return false;
		}
		return true;
	}
}