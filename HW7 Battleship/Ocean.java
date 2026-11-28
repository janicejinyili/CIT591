package battleship;

import java.util.Random;

public class Ocean {

	//Used to quickly determine which ship is in any given location
	private Ship[][]ships = new Ship[10][10];
	
    //The total number of shots fired by the user
	private int shotsFired;
	
    //The number of times a shot hit a ship. If the user shoots the same part of a ship more than once, every hit is counted, 
	//even though additional “hits” don’t do the user any good.
	private int hitCount;
	
	//The number of ships sunk (10 ships in all)
	private int shipsSunk;
	
	Random random=new Random();

	/**
	 * Constructor to initialize the variables and fill the grid with empty sea objects
	 */
	public Ocean() {
		for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                // create a new EmptySea object for each cell
                ships[i][j] = new EmptySea();
                ships[i][j].setBowRow(i);
                ships[i][j].setBowColumn(j);
            }
        }
		shotsFired=0;
		hitCount=0;
		shipsSunk=0;
	}
	
	/**
	 * Place all 10 ships in the grid randomly
	 */
	void placeAllShipsRandomly() {
		//create a list of ships that need to be added to the grid, starting from the largest
		Ship[] allShips=new Ship[10];
		allShips[0]=new Battleship();
		allShips[1]=new Cruiser();
		allShips[2]=new Cruiser();
		allShips[3]=new Destroyer();
		allShips[4]=new Destroyer();
		allShips[5]=new Destroyer();
		allShips[6]=new Submarine();
		allShips[7]=new Submarine();
		allShips[8]=new Submarine();
		allShips[9]=new Submarine();
		
		//place all 10 ships in the grid
		for (Ship currentShip:allShips) {
			boolean placed=false;
			//keep trying until finding a place to place the ship
			while(!placed) {
				//generate random coordinates of orientation, then assess whether that position is valid to place
				// the ship, then place the ship there
				int attemptRow=random.nextInt(10);
				int attemptColumn=random.nextInt(10);
				Boolean attemptHorizontal=random.nextBoolean();
				if(currentShip.okToPlaceShipAt(attemptRow, attemptColumn, attemptHorizontal, this)) {
					currentShip.placeShipAt(attemptRow, attemptColumn, attemptHorizontal, this);
					placed=true;
				}
			}
		}
	}
	
	/**
	 * assess whether the coordinate is occupied by a ship
	 * @param row
	 * @param column
	 * @return whether the coordinate as a ship
	 */
	boolean isOccupied(int row, int column) {
		// make sure the  indexes are not out of bound. this is useful for 
		//Ship's okToPlaceShip function
		if(row<0 || column<0 || row>9 || column>9) {
			return false;
		}
		//use getShipType to see if the position has a ship
		if(!ships[row][column].getShipType().equals("empty")) {
			return true;
		}
		else {
			return false;
		}
	}
	
	/**
	 * assess whether the shot is successful, i.e. the position has a ship that's not sunk
	 * increase the hitCount and maybe the shipsSunk if the shot is successful
	 * @return whether the shot is successful
	 */
	boolean shootAt(int row, int column) {
		//increment shots fired
		shotsFired++;
		
		//shoot the position and 
		//increment hit count and ships sunken according to the boolean functions;
		//if the shot is successful, return true
		if(ships[row][column].shootAt(row,column)) {
			if(ships[row][column].isSunk()) {
				shipsSunk++;
			}
			hitCount++;
			return true;
		}

		return false;
	}
	
	/**
	 * getter of shotsFired
	 * @return shotsFired
	 */
	int getShotsFired(){
		return shotsFired;
	}
	
	/**
	 * getter of hitCount
	 * @return hitCount
	 */
	int getHitCount(){
		return hitCount;
	}
	
	/**
	 * getter of shipsSunk
	 * @return shipsSunk
	 */
	int getShipsSunk() {
		return shipsSunk;
		
	}
	
	/**
	 * assess whether all ships are sunk
	 * @return whether the game is over
	 */
	boolean isGameOver() {
		// if all ships are sunk, the game is over
		if (this.getShipsSunk()==10) {
			return true;
		}
		return false;
	}
	
	/**
	 * getter of the ships array
	 * @return ships
	 */
	Ship[][] getShipArray(){
		return this.ships;
	}
	
	/**
	 * print the grid. print "." for unknown waters; print the ships if they have been shot or sunken
	 * print - if nothing is found there
	 */
	void print() {
		//print the column numbers
		System.out.println("  0 1 2 3 4 5 6 7 8 9");
		//loop through every index
		for(int i=0;i<10;i++) {
			//print the row numbers
			System.out.print(i+" ");
			for(int j=0;j<10;j++) {
				//if the ship has been hit, print the toString, either "x","-" or "s"
				if(ships[i][j].isHitAt(i,j)) {
					System.out.print(ships[i][j] + " ");
				}
				//if the ship has not been hit, print "."
				else {
					System.out.print("." + " ");
				}
			}
			System.out.println();
		}
		
	}
	
	/**
	 * print the grid with ships, for debugging only
	 */
	void printWithShips() {
		//print the column numbers
				System.out.println("  0 1 2 3 4 5 6 7 8 9");
				//loop through every index
				for(int i=0;i<10;i++) {
					//print the row numbers
					System.out.print(i+" ");
					for(int j=0;j<10;j++) {
						//print the ship type
						if(ships[i][j].getShipType().equals("battleship")) {
							System.out.print("b ");
						}
						else if(ships[i][j].getShipType().equals("cruiser")){
							System.out.print("c ");
						}
						else if(ships[i][j].getShipType().equals("destroyer")){
							System.out.print("d ");
						}
						else if(ships[i][j].getShipType().equals("submarine")){
							System.out.print("s ");
						}
						else if(ships[i][j].getShipType().equals("empty")){
							System.out.print("  ");
						}
					}
					System.out.println();
				}
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
