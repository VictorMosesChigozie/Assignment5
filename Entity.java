package mazegame;


//Base class for everything that can go forward on the 8 times 8 grid there
public abstract class Entity {
 
 // using protected so that the player and guard classes can be able to use it
 protected int myX;
 protected int myY;

 // arrange the starting points..
 public Entity(int xPos, int yPos) {
     myX = xPos;
     myY = yPos;
 }

 //the unique move logic will enter into the subclasses (Player/Guard)
 // this stays abstract because move styles are different
  
 public abstract void move(char moveKey, Map theMap);

 // simple getters to check where they are..
 public int getX() { 
     return myX; 
 }
 
 public int getY() { 
     return myY; 
 }
}