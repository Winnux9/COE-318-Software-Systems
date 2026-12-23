package coe318.lab6;

/**
 *
 * @author Winnux Ocampo
 */
public class Node {
    // Instance Variables
    private int id = 0;
    private static int nodeNextNum = -1;
    
    // Constructor
    public Node() {
        // Initialize the instance variables
        id = ++nodeNextNum;
    }
   
    @Override
    public String toString() {
    return "Node identifying number is " + Integer.toString(id);
    }
     
}
