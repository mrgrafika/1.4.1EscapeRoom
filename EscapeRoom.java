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
 */
public class EscapeRoom
{
  /* TO-DO: Process game commands from user input:
      right, left, up, down: move player size of move, m, if player try to go off grid or bump into wall, score decreases
      jump over 1 space: player cannot jump over walls
      pick up prize: score increases, if there is no prize, penalty
      help: display all possible commands
      end: reach the far right wall, score increase, game ends, if game ends without reaching far right wall, penalty
      replay: shows number of player steps and resets the board, player or another player can play the same board
        
      if player land on a trap, spring a trap to increase score: the program must first check if there is a trap, if none exists, penalty
      Note that you must adjust the score with any method that returns a score
      Optional: create a custom image for player - use the file player.png on disk
    */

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
      else if (input.equals("pickup") || input.equals("p"))
      {
        score += game.pickupPrize();
      }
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

        