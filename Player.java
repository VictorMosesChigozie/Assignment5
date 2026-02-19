package mazegame;


// This is my Player class that extends the Entity base class.
 // It handles the keyboard moves (WASD) and checks if we can actually step into the next tile.

public class Player extends Entity {


    public Player(int startingX, int startingY) {
        // this is pushing the pointss on top of the Entity 
        super(startingX, startingY);
    }


    @Override
    public void move(char moveChar, Map theGameMap) {
        // I'll track the "intended" next spot here before actually moving
        int tryX = myX;
        int tryY = myY;


        // processing the keyboard inputs... W is up, S is down etc.
        if (moveChar == 'W') {
            tryY = tryY + 1;
        }
        if (moveChar == 'S') {
            tryY = tryY - 1;
        }
        if (moveChar == 'A') {
            tryX = tryX - 1;
        }
        if (moveChar == 'D') {
            tryX = tryX + 1;
        }


        // 1. Boundary observance make sure we stay on the 8 times 8 grid
        int limit = theGameMap.getGridSize();
        if (tryX < 0 || tryX >= limit || tryY < 0 || tryY >= limit) {
            System.out.println("Wait! You cannot leave the grid boundaries.");
            return; // this makes them stop when they try to walk off the map
        }


        // 2. Wall Observance to see whether there is a wall blocking at this position 
        if (theGameMap.isWall(tryX, tryY) == true) {
            System.out.println("You have been blocked here!");
        } else {
            // This makes the road clear for movement. Update the actual protected coordinates
            this.myX = tryX;
            this.myY = tryY;
        }
    }
}