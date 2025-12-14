/** 
 * Activity 3.3.2
 *
 * A game board of NxM board of tiles.
 */
public class Board
{  
  private static String[] tileValues =
  { "lion", "lion",
    "penguin", "penguin",
    "dolphin", "dolphin",
    "fox", "fox",
    "monkey", "monkey",
    "turtle", "turtle" }; 

  private Tile[][] gameboard = new Tile[3][4];

  /**  
   * Constructor: populate gameboard in a known order (Step 11)
   */
  public Board()
  {
    int tileCount = 0;

    for (int row = 0; row < gameboard.length; row++)
    {
      for (int col = 0; col < gameboard[0].length; col++)
      {
        gameboard[row][col] = new Tile(tileValues[tileCount]);
        tileCount++;
      }
    }

    // used for testing only (confirm population) - Step 11
    // Uncomment to screenshot Step 11, then comment back out.
    /*
    for (Tile[] row : gameboard)
    {
      for (Tile t : row)
      {
        System.out.print(t.getValue() + "\t");
      }
      System.out.println();
    }
    */
  }

  /**
   * Step 14/15 version: show value only if tile isShowingValue(), else hidden.
   */
  public String toString()
  {
    String result = "";

    for (Tile[] row : gameboard)
    {
      for (Tile t : row)
      {
        if (t.isShowingValue())
          result += t.getValue() + "\t";
        else
          result += t.getHidden() + "\t";
      }
      result += "\n";
    }
    return result;
  }

  /**
   * Step 16: return true only if ALL tiles are matched
   */
  public boolean allTilesMatch()
  {
    for (Tile[] row : gameboard)
    {
      for (Tile t : row)
      {
        if (!t.matched())
          return false;
      }
    }
    return true;
  }

  /** Show one tile face up */
  public void showValue(int row, int col)
  {
    gameboard[row][col].show();
  }

  /**
   * Check if two tiles match. If match: foundMatch; else: hide both.
   */
  public String checkForMatch(int row1, int col1, int row2, int col2)
  {
    Tile t1 = gameboard[row1][col1];
    Tile t2 = gameboard[row2][col2];

    if (t1.equals(t2))
    {
      t1.foundMatch();
      t2.foundMatch();
      return "Match found!";
    }
    else
    {
      t1.hide();
      t2.hide();
      return "No match.";
    }
  }

  /**
   * Validate selection: in bounds AND tile not already matched
   */
  public boolean validateSelection(int row, int col)
  {
    if (row < 0 || row >= gameboard.length)
      return false;
    if (col < 0 || col >= gameboard[0].length)
      return false;
    if (gameboard[row][col].matched())
      return false;
    return true;
  }
}
