package mazegame;


import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;


// this is the main class where we run the game loop 
public class Main {
    
    public static void main(String[] args) {
        // Arranging the keyboard input very correctly here
        Scanner scan = new Scanner(System.in);
        
        // Creating the 8 by 8 board here
        Map mazeMap = new Map(8); 


        // POLYMORPHISM: putting everything in one list to move them together 
        List<Entity> gameList = new ArrayList<Entity>();
        
        // player starts at bottom-left (0,0) 
        Player me = new Player(0, 0); 
        
        // guard starts at a random spot so it is fair 
        Random r = new Random();
        int rx = r.nextInt(3) + 5; // putting him on the other side of the map 
        int ry = r.nextInt(3) + 5;
        Guard theBadGuy = new Guard(rx, ry); 


        gameList.add(me);
        gameList.add(theBadGuy);


        System.out.println("Starting the Maze Game...");
        System.out.println("Don't get caught by the guard while you find the gold.");


        boolean keepRunning = true;
        
        while (keepRunning == true) {
            // printing out current coordinates like the example 
            int myX = me.getX();
            int myY = me.getY();
            System.out.println("\nPlayer position: (" + myX + ", " + myY + ")");
            System.out.println("Guard position: (" + theBadGuy.getX() + ", " + theBadGuy.getY() + ")");
            
            System.out.print("Move (W/A/S/D): "); 
            String rawEntry = scan.next();
            char moveChar = rawEntry.toUpperCase().charAt(0);


            // moving the player and guard using polymorphism 
            for (int i = 0; i < gameList.size(); i++) {
                Entity e = gameList.get(i);
                e.move(moveChar, mazeMap);
            }


            // check if there is treasure at my new spot 
            boolean found = mazeMap.hasTreasure(me.getX(), me.getY());
            if (found == true) {
                mazeMap.removeTreasure(me.getX(), me.getY());
                System.out.println("You found a treasure!");
            }


            // check for game over conditions 
            if (me.getX() == theBadGuy.getX() && me.getY() == theBadGuy.getY()) {
                System.out.println("Caught by the guard! You have been defeated."); 
                keepRunning = false;
            } 
            
            // This will check if we collected every gold there
            int left = mazeMap.getCount();
            if (left == 0 && keepRunning == true) {
                System.out.println("You won!You have found the entire prize."); 
                keepRunning = false;
            }
        }
        
        System.out.println("Game has come to an end");
        scan.close();
    }
}