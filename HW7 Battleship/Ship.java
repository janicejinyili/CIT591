package battleship;

public abstract class Ship {
    
	//The row that contains the bow (front part of the ship)
	private int bowRow;
	
	//The column that contains the bow (front part of the ship)
	private int bowColumn;

	// The length of the ship
	private int length;

	// A boolean that represents whether the ship is going to be placed horizontally or vertically
	private boolean horizontal;

	//An array of booleans that indicate whether that part of the ship has been hit or not
	private boolean[] hit;

	
	public Ship(int length) {
		this.length=length;
		this.hit = new boolean[length];
		for (int i=0;i<length;i++) {
			this.hit[i]=false;
		}
	}
	
	
	/**
	 * @return the bowRow
	 */
	public int getBowRow() {
		return bowRow;
	}

	/**
	 * @param bowRow the bowRow to set
	 */
	public void setBowRow(int bowRow) {
		this.bowRow = bowRow;
	}

	/**
	 * @return the bowColumn
	 */
	public int getBowColumn() {
		return bowColumn;
	}

	/**
	 * @param bowColumn the bowColumn to set
	 */
	public void setBowColumn(int bowColumn) {
		this.bowColumn = bowColumn;
	}

	/**
	 * @return the length
	 */
	public int getLength() {
		return length;
	}

	/**
	 * @return the horizontal
	 */
	public boolean isHorizontal() {
		return horizontal;
	}

	/**
	 * @param horizontal the horizontal to set
	 */
	public void setHorizontal(boolean horizontal) {
		this.horizontal = horizontal;
	}

	/**
	 * @return the hit
	 */
	public boolean[] getHit() {
		return hit;
	}

	public abstract String getShipType();

	/**
	 * Assess whether the ship can be placed at the designated location by checking if the coordinates are out
	 * of bound and whether there's already ship(s) in the location
	 * @param row
	 * @param column
	 * @param horizontal
	 * @param ocean
	 * @return whether it's legal to place ship at the location
	 */
	boolean okToPlaceShipAt(int row, int column, boolean horizontal, Ocean ocean) {
		
		// get the coordinates that this ship will occupy, whether or not the coordinates land in the Ocean
		
		int newRow=row;
		int newColumn=column;
		
		int [][]spotTaken = new int[this.length][2];
		// the first spot taken is (row, column)
		spotTaken[0][0]=newRow;
		spotTaken[0][1]=newColumn;
		
		// for the length of the ship, find the every of the rest spots taken according to horizontal
		for (int i=1;i<this.length;i++) {
			if (horizontal) {
				newColumn--;
			}
			else {
				newRow--;
			}
			spotTaken[i][0]=newRow;
			spotTaken[i][1]=newColumn;
		}
		
		for (int i=0;i<this.length;i++) {
			//if any of the spot has coordinate out of range, return false
			if(spotTaken[i][0]<0 ||spotTaken[i][0]>9 || spotTaken[i][1]<0 ||spotTaken[i][1]>9) {
				return false;
			}
		}
		
		for (int i=0;i<this.length;i++) {
			//if any of the spot has a ship already, return false
			if(ocean.isOccupied(spotTaken[i][0], spotTaken[i][1])) {
				return false;
			}
		}
			
		for (int i=0;i<this.length;i++) {
			//if any of the spot and their 9 neighbor spots has a ship already, return false
			if(ocean.isOccupied(spotTaken[i][0], spotTaken[i][1])
			   || ocean.isOccupied(spotTaken[i][0]-1, spotTaken[i][1])
			   || ocean.isOccupied(spotTaken[i][0]+1, spotTaken[i][1])
			   || ocean.isOccupied(spotTaken[i][0], spotTaken[i][1]-1)
			   || ocean.isOccupied(spotTaken[i][0], spotTaken[i][1]+1)
			   || ocean.isOccupied(spotTaken[i][0]-1, spotTaken[i][1]-1)
			   || ocean.isOccupied(spotTaken[i][0]-1, spotTaken[i][1]+1)
			   || ocean.isOccupied(spotTaken[i][0]+1, spotTaken[i][1]-1)
			   || ocean.isOccupied(spotTaken[i][0]+1, spotTaken[i][1]+1)) {
				return false;
			}
		}
		return true;
	}

	/**
	 * Place the ship at the designated location by giving values to bowRow, bowColumn, 
	 * and horizontal variables, as well as put reference to the ship in the Ocean
	 * @param row
	 * @param column
	 * @param horizontal
	 * @param ocean
	 */
	void placeShipAt(int row, int column, boolean horizontal, Ocean ocean) {
		// set the instance variables, bowRow, bowColumn and horizontal
		this.bowRow=row;
		this.bowColumn=column;
		this.horizontal=horizontal;
		int newRow=row;
		int newColumn=column;
		// add reference to this ship to the ocean for the bow position
		ocean.getShipArray()[newRow][newColumn]=this;
		// add reference to this ship to the ocean for the rest of the spots according to the horizontal parameter
		for(int i=1;i<this.length;i++) {
			if (horizontal) {
				newColumn--;
			}
			else {
				newRow--;
			}
			ocean.getShipArray()[newRow][newColumn]=this;
		}
	}

	/**
	 * mark the part of the ship as shot according to the coordinate and return true if the shot happens
	 * return false if the ship is already sunk or not part of the ship is at the spot
	 * @param row
	 * @param column
	 * @return whether the ship is shot
	 */
	boolean shootAt(int row, int column) {
		//if the ship is already sunk, return false
		if(this.isSunk()) {
			return false;
		}
		int newRow=this.bowRow;
		int newColumn=this.bowColumn;
		// loop through every coordinate of the ship; if there's a match, mark that part as being hit and return true
		for(int i=0;i<this.length;i++) {
			if(newRow==row && newColumn==column) {
				hit[i]=true;
				return true;
			}
			if (this.horizontal) {
				newColumn--;
			}
			else {
				newRow--;
			}
		}
		//if none of the parts of the ship matches with the designated coordinate, return false
		return false;
	}
	
	/**
	 * 
	 * @return whether the ship is sunk by assessing the hit variable
	 */
	boolean isSunk() {
		//loop through each boolean in hit; if any part is not hit, the ship is not sunk
		for (boolean i:hit) {
			if(!i) {
				return false;
			}
		}
		return true;
	}
	
	/**
     * check if the specific part of the ship is hit.
     * * @param row 
     * @param column 
     * @return whether the coordinate has the ship and the part was hit
     */
    boolean isHitAt(int row,int column) {

        int newRow=this.bowRow;
        int newColumn=this.bowColumn;

        //loop through every part of the ship
        for (int i=0;i<this.length;i++) {
            
            //find the part if the ship corresponding to the given coordinates, and return the corresponding boolean in the hit array
            if (newRow==row && newColumn==column) {
                return this.hit[i]; 
            }
            //get to next part of the ship based on orientation
			if (this.horizontal) {
				newColumn--;
			}
			else {
				newRow--;
			}
        }
        return false;
    }
	
	/**
	 * @returns s if the ship is sunk, or x if the ship is not sunk
	 */
	@Override
	public String toString() {
		if(this.isSunk()) {
			return "s";
		}
		return "x";
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
