package battleship;

public class Submarine extends Ship {

    private static final String shipType = "submarine";
	
	
	/**
	 * set the length as 1 as the constructor
	 */
	public Submarine() {
		super(1);
	}

	/**
	 * return the ship type
	 */
	@Override
	public String getShipType() {
		return shipType;
	}
}
