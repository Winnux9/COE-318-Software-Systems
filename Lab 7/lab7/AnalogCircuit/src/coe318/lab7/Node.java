package coe318.lab7;
/**
 * Node increments ID number from 0 to n-1.
 * Order does not matter of nodes.
 *
 * @author Winnux Ocampo
 */
public class Node {
    // Instance Variables
    public int id = 0;
    private static int nodeNextNum = -1;
    
  /**
   * Construct a Node to increment
   * ID every time.
   */
    public Node() {
        // Initialize the instance variables
        id = ++nodeNextNum;
    }
    
  /**
   * Returns a String representation of
   * <em>this</em> in the format:
   * <pre>
   * ID (Integer)
   * </pre>
   * @return the String representation.
   */
    @Override
    public String toString() {
    return Integer.toString(id);
    }
     
}
