/*
* Problem 1: Escape Room
* 
* V1.0
* 10/10/2019
* Copyright(c) 2019 PLTW to present. All rights reserved
*/
/**
 * Create an escape room game where the player must navigate
 * to the other side of the screen in the fewest steps, while
 * avoiding obstacles and collecting prizes.
 *
 * How the requirements are met:
 *  - Running score: the variable score, updated with what GameGUI returns
 *  - Move and jump: movePlayer by 1 or 2 spaces, scored in scoreMove
 *  - Prize and trap: pickupPrize, isTrap and springTrap
 *  - Replay and quit: replay restarts the board, quit ends the while loop
 *  - Help leaves the score alone, an unknown command loses points
 */
public class EscapeRoom
{
  public static void main(String[] args) 
  {      
    // welcome message
    System.out.println("Welcome to EscapeRoom!");
    System.out.println("Get to the other side of the room, avoiding walls and invisible traps,");
    System.out.println("pick up all the prizes.\n");
    
    GameGUI game = new GameGUI();
    game.createBoard();

    // size of one space on the board, in pixels
    int m = 60;
    // points lost for a command the game does not know
    int invalidPenalty = 5;
    int trapPenalty = 5;
    int score = 0;

    // set up game
    boolean play = true;
    while (play)
    {
      // UserInput.getLine is a static method, called on the class name
      System.out.print("Enter command: ");
      String input = UserInput.getLine().trim().toLowerCase();

      // compound Boolean: either the full word or the short form works
      if (input.equals("right") || input.equals("r"))
      {
        score = scoreMove(score, game.movePlayer(m, 0));
      }
      else if (input.equals("left") || input.equals("l"))
      {
        score = scoreMove(score, game.movePlayer(-m, 0));
      }
      else if (input.equals("up") || input.equals("u"))
      {
        // screen y grows downward, so up is negative
        score = scoreMove(score, game.movePlayer(0, -m));
      }
      else if (input.equals("down") || input.equals("d"))
      {
        score = scoreMove(score, game.movePlayer(0, m));
      }
      // a jump moves 2 spaces; movePlayer still blocks it if a wall is in the way
      else if (input.equals("jump") || input.equals("jr"))
      {
        score = scoreMove(score, game.movePlayer(2 * m, 0));
      }
      else if (input.equals("jumpleft") || input.equals("jl"))
      {
        score = scoreMove(score, game.movePlayer(-2 * m, 0));
      }
      else if (input.equals("jumpup") || input.equals("ju"))
      {
        score = scoreMove(score, game.movePlayer(0, -2 * m));
      }
      else if (input.equals("jumpdown") || input.equals("jd"))
      {
        score = scoreMove(score, game.movePlayer(0, 2 * m));
      }
      // pickupPrize returns points for a prize, or a penalty if there is none
      else if (input.equals("pickup") || input.equals("p"))
      {
        score += game.pickupPrize();
      }
      // check for a trap under the player before springing it
      else if (input.equals("spring") || input.equals("s"))
      {
        if (game.isTrap(0, 0))
        {
          score += game.springTrap(0, 0);
        }
        else
        {
          System.out.println("THERE IS NO TRAP HERE TO SPRING");
          score -= trapPenalty;
        }
      }
      // save the step count first because replay resets it
      else if (input.equals("replay"))
      {
        int steps = game.getSteps();
        score += game.replay();
        System.out.println("Final score=" + score);
        System.out.println("steps=" + steps);
        score = 0;
      }
      else if (input.equals("help") || input.equals("?"))
      {
        printHelp();
      }
      else if (input.equals("quit") || input.equals("q"))
      {
        play = false;
      }
      else
      {
        System.out.println("INVALID COMMAND. Type help to see the commands.");
        score -= invalidPenalty;
      }

      System.out.println("score=" + score);
    }

    score += game.endGame();

    System.out.println("score=" + score);
    System.out.println("steps=" + game.getSteps());
  }

  /** Show every valid command. Does not change the score. */
  private static void printHelp()
  {
    System.out.println("Commands:");
    System.out.println("  right (r), left (l), up (u), down (d): move 1 space");
    System.out.println("  jump (jr), jumpleft (jl), jumpup (ju), jumpdown (jd): jump over 1 space");
    System.out.println("  pickup (p): pick up a prize");
    System.out.println("  spring (s): spring the trap under you");
    System.out.println("  replay: show score and steps, then reset the board");
    System.out.println("  help (?): show this list");
    System.out.println("  quit (q): end the game");
  }

  /**
   * Update the score after a move.
   *
   * @param score the score before the move
   * @param result what movePlayer returned: 0 if the player moved,
   *               or a negative penalty for a wall or the edge of the grid
   * @return the new score
   */
  private static int scoreMove(int score, int result)
  {
    if (result == 0)
    {
      score++;
    }
    else
    {
      score += result;
    }
    return score;
  }
}
