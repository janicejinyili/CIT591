package rpg;

/**
 * This is a simplified version of a role-playing game.
 */
public class GameControl {

  /**
   * Creates a human player to play the game.
   */
  HumanPlayer human = new HumanPlayer();

  /**
   * Creates a computer player to play the game.
   */
  ComputerPlayer computer = new ComputerPlayer();

  /**
   * Prints the game's context and rules.
   * Note: This method does not take any parameters and does not return anything.
   */
  public void printInstructions(){
    System.out.println();
    System.out.println("Welcome to the final battle against enemy forces. You will be facing off against the computer.");
    System.out.println("Each of you will have 3 units with randomly generated jobs and levels.");
    System.out.println("The jobs are: mage, knight, and archer. Archers are strong against mages, but weak against knights.");
    System.out.println("Mages are strong against knights, but weak against archers. Knights are strong against archers, but weak against mages.");
    System.out.println("There are two moves: attack (deal damage to one target) and block (temporarily increase defense).");
    System.out.println("Combat is turn based; all your love units will take a turn and then all the computer's live units will take a turn.");
    System.out.println("You have 10 turns to defeat the computer. If both players still have units standing, you only win ");
    System.out.println("if the combined HP of your units exceeds the computer's.");
    System.out.println();
  }
  
  /**
   * Prints the current status of all human units and all computer units.
   * Note: This method does not take any parameters and does not return anything.
   */
  public void printStatus(){
    System.out.println();
    System.out.println("Your units:");
    this.human.getFalia().printCurrentStatus();
    this.human.getErom().printCurrentStatus();
    this.human.getAma().printCurrentStatus();
    System.out.println();
    System.out.println("Computer units:");
    this.computer.getCriati().printCurrentStatus();
    this.computer.getLedde().printCurrentStatus();
    this.computer.getTyllion().printCurrentStatus();
    System.out.println();
  }

  /**
   * Takes the human player's turn by calling moveUnit on each of the human player's three units: Falia, Erom, and Ama.
   * Prints the unit's job and level before moving it. Checks if there is no winner before proceeding to the next move.
   * If there is a winner between the first and second unit's turn or between the second and third unit's turn,
   * then return out of the method to end the human turn.
   * Resets any computer temporary defense after all human units have made their move.
   * Note: This method does not return anything.
   * @param turn int representing the current turn that the game is on.
   */
  public void takeHumanTurn(int turn){
    
	// make move for Falia and check whether the game ended afterward
	System.out.println();
    System.out.println(this.human.getFalia().getJob() + " Falia (LV: " + this.human.getFalia().getLevel() + ") is ready to act:");
  
	this.human.moveUnit(this.human.falia, computer);
    if (this.getWinner(turn) != null) {
    	  return;
    }
    // make move for Erom and check whether the game ended afterward
    System.out.println(this.human.getErom().getJob() + " Erom (LV: " + this.human.getErom().getLevel() + ") is ready to act:");
    this.human.moveUnit(this.human.erom, computer);
    if (this.getWinner(turn) != null) {
    	return;
    }
    // make move for Ama 
    System.out.println(this.human.getAma().getJob() + " Ama (LV: " + this.human.getAma().getLevel() + ") is ready to act:");
    this.human.moveUnit(this.human.ama, computer);
    // reset the defense for computer units
    computer.resetTemporaryDefense();
  }

  /**
   * Takes the computer player's turn and resets any human temporary defense after the computer has made its moves.
   * Note: This method does not take any parameters and does not return anything.
   */
  public void takeComputerTurn(){
    // let the computer user the strategy
    this.computer.strategy(this.human.getFalia(), this.human.getErom(), this.human.getAma());
    // reset the defense for human units
    this.human.resetTemporaryDefense();

  }

  /**
   * Gets the winner of the game based on the turn parameter and whether one of the players has been knocked out.
   * If the turn is less than 10, return null if both players are alive, otherwise return the winner if the opposing player is knocked out.
   * If both players still have living units after 10 turns, then the player with the greatest sum of HP wins, otherwise it is a tie.
   * @param turn int representing the current turn that the game is on.
   * @return String representing who won the game ("human" or "computer") or "tie" if there is a tie.
   * Return null if both players are still alive and the current turn is less than 10.
   */
	public String getWinner(int turn) {
		// if there are less than 10 turns
		if (turn < 10) {
			// if all human's units have 0 hp, return human
			if (this.human.isKnockedOut()) {
				return "computer";
			}
			// if all computer's units have 0 hp, return human
			else if (this.computer.isKnockedOut()) {
				return "human";
			}
			// if neither human's now computer's units have 0 hp, return null
			else {
				return null;
			}
		}
		// if there are 10 turns
		else {
			// add the total hps of all units for human and computer. Then compare the total hps to decide the winner
			int humanTotalHp = this.human.getAma().getHp() + this.human.getFalia().getHp() + this.human.getErom().getHp();
			int computerTotalHp = this.computer.getCriati().getHp() + this.computer.getLedde().getHp()+ this.computer.getTyllion().getHp();
			if (humanTotalHp > computerTotalHp) {
				return "human";
			}
			else if (humanTotalHp < computerTotalHp) {
				return "computer";
			}
			else {
				return "tie";
			}
			
		}

	}

  /**
   * Creates an instance of GameControl and contains the flow of this role-playing game.
   * Note: This method does not return anything.
   * @param args Not used.
   */
  public static void main(String[] args){


    //TODO: create GameControl object and print the game instructions
	GameControl newGame = new GameControl();
	newGame.printInstructions();
	newGame.printStatus();

    //TODO: initialize a String variable to keep track of the winner
	String winner = "";
    //TODO: initialize a boolean variable to keep track of whether someone has won within 10 turns
	boolean tenTurns = false;

    /*
     *  TODO: Create a loop that runs 10 times or exits if there is a winner. In each iteration:
     *    - print the current turn number
     *    - print the current status of all units. Hint: printStatus() is given to you in this class
     *    - take the human player's turn
     *    - check for a winner and update your String variable and boolean variable accordingly
     *    - print the current status of all units. Hint: printStatus() is given to you in this class
     *    - take the computer player's turn
     *    - check for a winner and update your String variable and boolean variable accordingly
     */
	for (int i = 1; i<11; i++) {
		//print the current turn number and status
		System.out.println("================================================================================");
		System.out.println("Turn " + i);
		newGame.printStatus();
		//take the human player's turn
		newGame.takeHumanTurn(i);
		//check for a winner and update the string and boolean variables accordingly
		tenTurns = i>= 10;
		winner = newGame.getWinner(i);
		// break the loop is a winner is decided
		if (winner != null) {
			break;
		}
		// 
		newGame.printStatus();
		//take the human player's turn
		newGame.takeComputerTurn();
		//check for a winner and update winner accordingly
		winner = newGame.getWinner(i);
		// break the loop is a winner is decided
		if (winner != null) {
			break;
		}
	}

    //TODO: Find the winner if there wasn't one determined within the 10 turns
	if (!tenTurns) {
		winner = newGame.getWinner(10);
	}

    //TODO: Print the end result of the game
	if (winner == "human") {
    System.out.println();
		System.out.println("You've defeated the enemy!");
	}
	else if (winner == "computer") {
    System.out.println();
		System.out.println("All your heroes have been defeated, enemy forces have won!");
	}
	else if (winner == "tie") {
    System.out.println();
		System.out.println("Nobody wins!");
	}

  }
}