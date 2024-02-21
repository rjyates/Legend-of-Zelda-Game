::@echo off
javac Game.java View.java Controller.java Model.java Tile.java Link.java Json.java Sprite.java Pot.java Boomerang.java
if %errorlevel% neq 0 (
	echo There was an error; exiting now.	
) else (
	echo Compiled correctly!  Running Game...
	Java Game
)
