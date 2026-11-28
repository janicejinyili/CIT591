package battleship;

public class EmptySea extends Ship {
	


	/**
	 * set the length as 1 as the constructor
	 */
	public EmptySea() {
		super(1);
	}

	/**
	 * always returns false
	 */
	@Override
	boolean shootAt(int row, int column) {
		this.getHit()[0]=true;
		return false;
	}
	
	/**
	 * always returns false
	 */
	@Override
	boolean isSunk() {
		return false;
	}
	
	/**
	 * always returns -
	 */
	@Override
	public String toString() {
		return "-";
	}
	
	/**
	 * always returns "empty"
	 */
	@Override
	public String getShipType() {
		return "empty";
	}
	


	
	
	
	
	
	
}
