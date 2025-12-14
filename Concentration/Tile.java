/**
 * Activity 3.3.1
 * 
 * A tile in the game of Concentration
 * 
 * Tiles are arranged on an n x m board, represented in a 2D array.
 * 
 * A tile is similar to a playing card and tiles are 
 * shown in 1 of 3 states:
 *   with their value (face up)
 *   as hidden (face down)
 *   as matched (no longer in play)
 * 
 */
public class Tile
{   
  private boolean isMatched;
  private boolean isShowing;
  
  private String value;
  private String hidden;
  private String matched;

  /**
   * Construct a tile with a string value. The default state
   * of a tile is hidden (face down) on the board and is unmatched.
   * 
   * @param value the string value of the tile (face up value)
   */
  public Tile(String value) 
  {
    this.value = value; // face up value
    isMatched = false;
    isShowing = false;
    hidden = "_____";   // face down value
    matched = "  *  ";  // no longer in play
  }

  /** Get the face-up value */
  public String getValue()
  {
    return value;
  }

  /** Get the face-down value */
  public String getHidden()
  {
    return hidden;
  }

  /** Show tile (turn face up) */
  public void show()
  {
    isShowing = true;
  }

  /** Hide tile (turn face down) */
  public void hide()
  {
    isShowing = false;
  }

  /** True if tile is currently showing its value */
  public boolean isShowingValue()
  {
    return isShowing;
  }

  /** Mark tile as matched and change how it is displayed */
  public void foundMatch()
  {
    isMatched = true;
    value = matched;
    hidden = matched;
  }

  /**
   * Determine if this tile has been previously matched
   * (AP activity expects this method name)
   */
  public boolean matched()
  {
    return isMatched;
  }

  /** Compare if two tiles have the same original value */
  public boolean equals(Tile tile)
  {
    // NOTE: This compares the current value string; works for this activity setup.
    return this.value.equals(tile.value);
  }

  /** Return what should be printed for this tile (default = value) */
  public String toString()
  {
    return value;
  }
}
