package battleship;

public class Battleship extends Ship {

	
	private static final String shipType = "battleship";
	//private static final int length = 4;
	
	/**
	 * set the length as 4 as the constructor
	 */
	public Battleship() {
		super(4);
	}

	/**
	 * return the ship type
	 */
	@Override
	public String getShipType() {
		return shipType;
	}
}
