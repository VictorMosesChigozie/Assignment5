package mazegame;



//This is the guard class that goes throughh the eight time eight grid
public class Guard extends Entity {


public Guard(int gx, int gy) {
super(gx, gy);
}


@Override
public void move(char ignoreThis, Map levelMap) {
// I'm using Math.random to pick a number between 0 and 3
double randomNum = Math.random() * 4;
int step = (int) randomNum;

int xNext = this.myX;
int yNext = this.myY;


// I will observe each step very well to avoid using a clean switch
if (step == 0) {
yNext = yNext + 1; // move up
} else if (step == 1) {
yNext = yNext - 1; // move down
} else if (step == 2) {
xNext = xNext - 1; // move left
} else if (step == 3) {
xNext = xNext + 1; // move right
}


// Boundary observing for the 8x8 grid
int size = levelMap.getGridSize();
if (xNext >= 0 && xNext < size && yNext >= 0 && yNext < size) {

// I make the guard to stay away from the walls
if (levelMap.isWall(xNext, yNext) == false) {
 this.myX = xNext;
 this.myY = yNext;
 // debug print views to observewhere the guard goes when is moving
 System.out.println("Guard is chilling at: " + xNext + "," + yNext);
}
}
}
}