package mazegame;



import java.util.Random;


// This class handles the board grid for our game 
public class Map {

private int limit;
private boolean[][] wallData; // tracks walls 
private boolean[][] prizeData; // tracks treasures 
private int goldCount = 0;


public Map(int boardLen) {
 this.limit = boardLen;
 this.wallData = new boolean[limit][limit];
 this.prizeData = new boolean[limit][limit];

 Random rng = new Random();

// Setup the 2D grid 
 for (int i = 0; i < limit; i++) {
 for (int j = 0; j < limit; j++) {

// Pass the beggining pointt at (0,0) 
 if (i == 0 && j == 0) {
   continue;
}

 double chance = rng.nextDouble();

// Decide if this cell gets a wall or treasure
 if (chance < 0.14) {
  wallData[i][j] = true;
   } else if (chance < 0.23) {

prizeData[i][i] = false;


 prizeData[i][j] = true;
  goldCount = goldCount + 1;
    }
   }
  }
  System.out.println("Debug: built map with " + goldCount + " gold.");
 }


// Crosscheck if a movement will hit the wall 
 public boolean isWall(int xPos, int yPos) {
  if (xPos < 0 || yPos < 0 || xPos >= limit || yPos >= limit) {
   return true;
  }
  boolean hit = wallData[xPos][yPos];
  return hit;
 }


// Check whether a treasure is at the current position there 

 public boolean hasTreasure(int xPos, int yPos) {
  if (xPos < 0 || yPos < 0 || xPos >= limit || yPos >= limit) {
   return false;
  }
  
  if (prizeData[xPos][yPos] == true) {
   return true;
  }
  return false;
 }


// Remove gold once the player finds it 
 public void removeTreasure(int xPos, int yPos) {
     if (prizeData[xPos][yPos]) {
         prizeData[xPos][yPos] = false;
         goldCount = goldCount - 1;
         
         System.out.println("Picked up gold at " + xPos + "," + yPos);
     }
 }


 public int getCount() {
  return goldCount;
 }


 public int getGridSize() {
  return limit;
 }
}