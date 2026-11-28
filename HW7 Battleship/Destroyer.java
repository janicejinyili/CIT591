package battleship;

public class Destroyer extends Ship {
	
	private static final String shipType = "destroyer";
	
	
	/**
	 * set the length as 2 as the constructor
	 */
	public Destroyer() {
		super(2);
	}

	/**
	 * return the ship type
	 */
	@Override
	public String getShipType() {
		return shipType;
	}

}
