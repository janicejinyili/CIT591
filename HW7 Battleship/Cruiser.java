package battleship;

public class Cruiser extends Ship {


	private static final String shipType = "cruiser";
	
	
	/**
	 * set the length as 3 as the constructor
	 */
	public Cruiser() {
		super(3);
	}

	/**
	 * return the ship type
	 */
	@Override
	public String getShipType() {
		return shipType;
	}
}
