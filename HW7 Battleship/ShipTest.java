package battleship;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ShipTest {

	Ocean ocean;
	Ship ship;
	
	@BeforeEach
	void setUp() throws Exception {
		ocean = new Ocean();
	}

	@Test
	void testGetLength() {
		ship = new Battleship();
		assertEquals(4, ship.getLength());

		//test for cruiser
		ship = new Cruiser();
		assertEquals(3, ship.getLength());
		
		//test for destroyer 
		ship = new Destroyer();
		assertEquals(2, ship.getLength());

		//test for submarine 
		ship = new Submarine();
		assertEquals(1, ship.getLength());
	}

	@Test
	void testGetBowRow() {
		Ship battleship = new Battleship();
		int row = 0;
		int column = 4;
		boolean horizontal = true;
		battleship.placeShipAt(row, column, horizontal, ocean);
		assertEquals(row, battleship.getBowRow());
		
		//test for cruiser
		Ship cruiser = new Cruiser();
		row = 2;
		column = 4;
		horizontal = true;
		cruiser.placeShipAt(row, column, horizontal, ocean);
		assertEquals(row, cruiser.getBowRow());
		
		//test for destroyer
		Ship destroyer = new Destroyer();
		row = 4;
		column = 4;
		horizontal = true;
		destroyer.placeShipAt(row, column, horizontal, ocean);
		assertEquals(row, destroyer.getBowRow());
		
		//test for submarine
		Ship submarine = new Submarine();
		row = 6;
		column = 4;
		horizontal = true;
		submarine.placeShipAt(row, column, horizontal, ocean);
		assertEquals(row, submarine.getBowRow());
	}

	@Test
	void testGetBowColumn() {
		Ship battleship = new Battleship();
		int row = 0;
		int column = 4;
		boolean horizontal = true;
		battleship.placeShipAt(row, column, horizontal, ocean);
		battleship.setBowColumn(column);
		assertEquals(column, battleship.getBowColumn());	
		
		// test for cruiser
		Ship cruiser = new Cruiser();
		row = 2;
		column = 5;
		horizontal = true;
		cruiser.placeShipAt(row, column, horizontal, ocean);
		assertEquals(column, cruiser.getBowColumn());

		// test for destroyer
		Ship destroyer = new Destroyer();
		row = 4;
		column = 6;
		horizontal = true;
		destroyer.placeShipAt(row, column, horizontal, ocean);
		assertEquals(column, destroyer.getBowColumn());

		// test for submarine
		Ship submarine = new Submarine();
		row = 6;
		column = 7;
		horizontal = true;
		submarine.placeShipAt(row, column, horizontal, ocean);
		assertEquals(column, submarine.getBowColumn());
	}

	@Test
	void testGetHit() {
		ship = new Battleship();
		boolean[] hits = new boolean[4];
		assertArrayEquals(hits, ship.getHit());
		assertFalse(ship.getHit()[0]);
		assertFalse(ship.getHit()[1]);

		// test for cruiser
		ship = new Cruiser();
		hits = new boolean[3];
		assertArrayEquals(hits, ship.getHit());

		// test for destroyer
		ship = new Destroyer();
		hits = new boolean[2];
		assertArrayEquals(hits, ship.getHit());

		// test for submarine
		ship = new Submarine();
		hits = new boolean[1];
		assertArrayEquals(hits, ship.getHit());
	}
	
	@Test
	void testGetShipType() {
		ship = new Battleship();
		assertEquals("battleship", ship.getShipType());
		
		//test for cruiser
		ship = new Cruiser();
		assertEquals("cruiser", ship.getShipType());

		//test for submarine
		ship = new Submarine();
		assertEquals("submarine", ship.getShipType());

		//test for destroyer
		ship = new Destroyer();
		assertEquals("destroyer", ship.getShipType());
	}
	
	@Test
	void testIsHorizontal() {
		Ship battleship = new Battleship();
		int row = 0;
		int column = 4;
		boolean horizontal = true;
		battleship.placeShipAt(row, column, horizontal, ocean);
		assertTrue(battleship.isHorizontal());

		// test for cruiser
		Ship cruiser = new Cruiser();
		row = 2;
		column = 5;
		horizontal = true;
		cruiser.placeShipAt(row, column, horizontal, ocean);
		assertTrue(cruiser.isHorizontal());

		// test for destroyer
		Ship destroyer = new Destroyer();
		row = 4;
		column = 6;
		horizontal = true;
		destroyer.placeShipAt(row, column, horizontal, ocean);
		assertTrue(destroyer.isHorizontal());

		// test for submarine
		Ship submarine = new Submarine();
		row = 6;
		column = 7;
		horizontal = false;
		submarine.placeShipAt(row, column, horizontal, ocean);
		assertFalse(submarine.isHorizontal());
	}
	
	@Test
	void testSetBowRow() {
		Ship battleship = new Battleship();
		int row = 0;
		int column = 4;
		boolean horizontal = true;
		battleship.setBowRow(row);
		assertEquals(row, battleship.getBowRow());

		// test for cruiser
		Ship cruiser = new Cruiser();
		row = 2;
		column = 4;
		horizontal = true;
		cruiser.setBowRow(row);
		assertEquals(row, cruiser.getBowRow());

		// test for submarine
		Ship submarine = new Submarine();
		row = 4;
		column = 4;
		horizontal = true;
		submarine.setBowRow(row);
		assertEquals(row, submarine.getBowRow());

		// test for destroyer
		Ship destroyer = new Destroyer();
		row = 6;
		column = 4;
		horizontal = true;
		destroyer.setBowRow(row);
		assertEquals(row, destroyer.getBowRow());

	}

	@Test
	void testSetBowColumn() {
		Ship battleship = new Battleship();
		int row = 0;
		int column = 4;
		boolean horizontal = true;
		battleship.setBowColumn(column);
		assertEquals(column, battleship.getBowColumn());

		// test for cruiser
		Ship cruiser = new Cruiser();
		row = 2;
		column = 4;
		horizontal = true;
		cruiser.setBowColumn(column);
		assertEquals(column, cruiser.getBowColumn());

		// test for submarine
		Ship submarine = new Submarine();
		row = 4;
		column = 4;
		horizontal = true;
		submarine.setBowColumn(column);
		assertEquals(column, submarine.getBowColumn());

		// test for destroyer
		Ship destroyer = new Destroyer();
		row = 6;
		column = 4;
		horizontal = true;
		destroyer.setBowColumn(column);
		assertEquals(column, destroyer.getBowColumn());
	}

	@Test
	void testSetHorizontal() {
		Ship battleship = new Battleship();
		int row = 0;
		int column = 4;
		boolean horizontal = true;
		battleship.setHorizontal(horizontal);
		assertTrue(battleship.isHorizontal());

		// test for cruiser
		Ship cruiser = new Cruiser();
		row = 2;
		column = 4;
		horizontal = true;
		cruiser.setHorizontal(horizontal);
		assertTrue(cruiser.isHorizontal());

		// test for destroyer
		Ship destroyer = new Destroyer();
		row = 4;
		column = 4;
		horizontal = true;
		destroyer.setHorizontal(horizontal);
		assertTrue(destroyer.isHorizontal());

		// test for submarine
		Ship submarine = new Cruiser();
		row = 6;
		column = 4;
		horizontal = true;
		submarine.setHorizontal(horizontal);
		assertTrue(submarine.isHorizontal());
	}

	@Test
	void testOkToPlaceShipAt() {

		// test when other ships are not in the ocean
		Ship battleship = new Battleship();
		int row = 0;
		int column = 4;
		boolean horizontal = true;
		boolean ok = battleship.okToPlaceShipAt(row, column, horizontal, ocean);
		assertTrue(ok, "OK to place ship here.");

		// test to place a destroyer
		Ship destroyer = new Destroyer();
		assertFalse(destroyer.okToPlaceShipAt(0, 0, false, ocean), "should be false as it is out of bound");

		// test to place a submarine
		Ship submarine = new Submarine();
		assertTrue(submarine.okToPlaceShipAt(0, 0, false, ocean), "should be able to place it");

		// test to place a cruiser
		Ship cruiser = new Cruiser();
		assertFalse(cruiser.okToPlaceShipAt(0, 0, false, ocean), "should be false as it is out of bound");
	}
	
	@Test
	void testOkToPlaceShipAtAgainstOtherShipsOneBattleship() {

		// test when other ships are in the ocean

		// place first ship
		Battleship battleship1 = new Battleship();
		int row = 0;
		int column = 4;
		boolean horizontal = true;
		boolean ok1 = battleship1.okToPlaceShipAt(row, column, horizontal, ocean);
		assertTrue(ok1, "OK to place ship here.");
		battleship1.placeShipAt(row, column, horizontal, ocean);

		// test second ship
		Battleship battleship2 = new Battleship();
		row = 1;
		column = 4;
		horizontal = true;
		boolean ok2 = battleship2.okToPlaceShipAt(row, column, horizontal, ocean);
		assertFalse(ok2, "Not OK to place ship vertically adjacent below.");

		// test third ship
		Cruiser cruiser = new Cruiser();
		row = 0;
		column = 4;
		horizontal = true;
		boolean ok3 = cruiser.okToPlaceShipAt(row, column, horizontal, ocean);
		assertFalse(ok3, "Not OK to place ship where there already is one");

		// test third ship
		Cruiser cruiser2 = new Cruiser();
		row = 3;
		column = 0;
		horizontal = false;
		boolean ok4 = cruiser2.okToPlaceShipAt(row, column, horizontal, ocean);
		assertFalse(ok4, "Not OK to place ship adjacent to another one");
	}

	@Test
	void testPlaceShipAt() {
		
		Ship battleship = new Battleship();
		int row = 0;
		int column = 4;
		boolean horizontal = true;
		battleship.placeShipAt(row, column, horizontal, ocean);
		assertEquals(row, battleship.getBowRow());
		assertEquals(column, battleship.getBowColumn());
		assertTrue(battleship.isHorizontal());
		
		assertEquals("empty", ocean.getShipArray()[0][0].getShipType());
		assertEquals(battleship, ocean.getShipArray()[0][1]);
		

		//test for destroyer
		Ship destroyer = new Destroyer();
		row = 2;
		column = 4;
		horizontal = true;
		destroyer.placeShipAt(row, column, horizontal, ocean);
		assertEquals(row, destroyer.getBowRow());
		assertEquals(column, destroyer.getBowColumn());
		assertTrue(destroyer.isHorizontal());
		assertEquals(destroyer, ocean.getShipArray()[2][4]);

		// test for cruiser
		Ship cruiser = new Cruiser();
		row = 2;
		column = 4;
		horizontal = true;
		cruiser.placeShipAt(row, column, horizontal, ocean);
		assertEquals(row, cruiser.getBowRow());
		assertEquals(column, cruiser.getBowColumn());
		assertTrue(cruiser.isHorizontal());
		assertEquals(cruiser, ocean.getShipArray()[2][4]);

		// test for submarine
		Ship submarine = new Submarine();
		row = 2;
		column = 4;
		horizontal = true;
		submarine.placeShipAt(row, column, horizontal, ocean);
		assertEquals(row, submarine.getBowRow());
		assertEquals(column, submarine.getBowColumn());
		assertTrue(submarine.isHorizontal());
		assertEquals(submarine, ocean.getShipArray()[2][4]);
	}

	@Test
	void testShootAt() {
		
		Ship battleship = new Battleship();
		int row = 0;
		int column = 9;
		boolean horizontal = true;
		battleship.placeShipAt(row, column, horizontal, ocean);
		
		assertFalse(battleship.shootAt(1, 9));
		boolean[] hitArray0 = {false, false, false, false};
		assertArrayEquals(hitArray0, battleship.getHit());
		
		//test for cruiser
		Ship cruiser = new Cruiser();
		row = 2;
		column = 9;
		horizontal = true;
		cruiser.placeShipAt(row, column, horizontal, ocean);
		
		assertTrue(cruiser.shootAt(2, 9));
		boolean[] hitArray1 = {true, false,false};
		assertArrayEquals(hitArray1, cruiser.getHit());
		
		// test for destroyer
		Ship destroyer = new Destroyer();
		row = 4;
		column = 9;
		horizontal = true;
		destroyer.placeShipAt(row, column, horizontal, ocean);

		assertTrue(destroyer.shootAt(4, 9));
		boolean[] hitArray2 = { true, false };
		assertArrayEquals(hitArray2, destroyer.getHit());

		// test for submarine
		Ship submarine = new Submarine();
		row = 6;
		column = 9;
		horizontal = true;
		submarine.placeShipAt(row, column, horizontal, ocean);

		assertTrue(submarine.shootAt(6, 9));
		boolean[] hitArray3 = { true };
		assertArrayEquals(hitArray3, submarine.getHit());
	}
	
	@Test
	void testIsSunk() {
		
		Ship submarine = new Submarine();
		int row = 3;
		int column = 3;
		boolean horizontal = true;
		submarine.placeShipAt(row, column, horizontal, ocean);
		
		assertFalse(submarine.isSunk());
		assertFalse(submarine.shootAt(5, 2));
		assertFalse(submarine.isSunk());
		
		//test for destroyer
		Ship destroyer = new Destroyer();
		row = 5;
		column = 3;
		horizontal = true;
		destroyer.placeShipAt(row, column, horizontal, ocean);
		
		assertFalse(destroyer.isSunk());
		assertTrue(destroyer.shootAt(5, 3));
		assertFalse(destroyer.isSunk());
		assertTrue(destroyer.shootAt(5, 2));
		assertTrue(destroyer.isSunk());

		// test for another destroyer
		Ship destroyer2 = new Destroyer();
		row = 7;
		column = 3;
		horizontal = true;
		destroyer2.placeShipAt(row, column, horizontal, ocean);

		assertFalse(destroyer2.isSunk());
		assertTrue(destroyer2.shootAt(7, 3));
		assertFalse(destroyer2.isSunk());
		assertTrue(destroyer2.shootAt(7, 2));
		assertTrue(destroyer2.isSunk());

		// test for another destroyer
		Ship destroyer3 = new Destroyer();
		row = 9;
		column = 3;
		horizontal = true;
		destroyer3.placeShipAt(row, column, horizontal, ocean);

		assertFalse(destroyer3.isSunk());
		assertTrue(destroyer3.shootAt(9, 3));
		assertFalse(destroyer3.isSunk());
		assertTrue(destroyer3.shootAt(9, 2));
		assertTrue(destroyer3.isSunk());
		
	}

	@Test
	void testToString() {
		
		Ship battleship = new Battleship();
		assertEquals("x", battleship.toString());
		
		int row = 9;
		int column = 1;
		boolean horizontal = false;
		battleship.placeShipAt(row, column, horizontal, ocean);
		battleship.shootAt(9, 1);
		assertEquals("x", battleship.toString());
		
		//test for destroyer
		Ship destroyer = new Destroyer();
		assertEquals("x", destroyer.toString());
		row = 0;
		column = 4;
		horizontal = true;
		destroyer.placeShipAt(row, column, horizontal, ocean);
		destroyer.shootAt(0, 4);
		destroyer.shootAt(0, 3);
		assertEquals("s", destroyer.toString());

		// test for cruiser
		Ship cruiser = new Cruiser();
		assertEquals("x", cruiser.toString());
		row = 0;
		column = 4;
		horizontal = true;
		cruiser.placeShipAt(row, column, horizontal, ocean);
		cruiser.shootAt(0, 4);
		cruiser.shootAt(0, 3);
		cruiser.shootAt(0, 2);
		assertEquals("s", cruiser.toString());

		// test for submarine
		Ship submarine = new Submarine();
		assertEquals("x", submarine.toString());
		row = 0;
		column = 6;
		horizontal = true;
		submarine.placeShipAt(row, column, horizontal, ocean);
		submarine.shootAt(0, 6);
		assertEquals("s", submarine.toString());
	}

}
