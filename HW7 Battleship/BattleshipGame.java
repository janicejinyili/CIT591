package battleship;

import java.util.Scanner;

public class BattleshipGame {

	
	
	public static void main(String[] args) {
		System.out.println("Welcome to Battleship!");
		System.out.println();
		//create a new Ocean and fill it with ships at random locations
		Ocean ocean = new Ocean();
        ocean.placeAllShipsRandomly();
        Scanner scan = new Scanner(System.in);
        //run the game 
        runGame(ocean,scan);
        scan.close();
	}
	
	/**
	 * run the game flow
	 * @param ocean the grid
	 * @param scan
	 */
	private static void runGame(Ocean ocean, Scanner scan) {
		//run the game until isGameOver returns true
        while (!ocean.isGameOver()) {
        	//print the grid and instructions
        	ocean.print();
        	//System.out.println();
        	//ocean.printWithShips();
            System.out.println("-------------------------------------------");
            System.out.println("Shots Fired: " + ocean.getShotsFired());
            System.out.println("Hits Successful: " + ocean.getHitCount());
            System.out.println("Ships Sunk:  " + ocean.getShipsSunk());
            System.out.println("-------------------------------------------");
            
            //get row and column input
            System.out.println();
            System.out.println("Please enter the row and column numbers sequentially, separated by space or enter");
            int row = scan.nextInt();
            int column = scan.nextInt();
            //process the shot
            processShot(ocean,row,column);
        }
        //print the final status
        System.out.println("Game End! Thank you for playing!");
        System.out.println();
        ocean.print();
        System.out.println("-------------------------------------------");
        System.out.println("Shots Fired: " + ocean.getShotsFired());
        System.out.println("Hits Successful: " + ocean.getHitCount());
        System.out.println("Ships Sunk:  " + ocean.getShipsSunk());
        System.out.println("-------------------------------------------");
        
    }
	
	/**
	 * process the shot but record the hit/sunk status and print the messages
	 * @param ocean the grid
	 * @param row the row number
	 * @param col the column number
	 */
    private static void processShot(Ocean ocean, int row, int col) {
        //find the ship at the location and shoot it
        Ship attemptShip = ocean.getShipArray()[row][col];
        boolean hit = ocean.shootAt(row, col);
        
        if(hit) {
            //if the hit was successful, check if the ship is sank and print accordingly
            if (attemptShip.isSunk()) {
                System.out.println("You sank a " + attemptShip.getShipType() + "!");
            } else {
                System.out.println("You hit a ship!");
            }
        } else {
            //if the hit was not successful, give a miss message
            System.out.println("You did not hit a ship.");
        }
        System.out.println();
        System.out.println();
    }

}
