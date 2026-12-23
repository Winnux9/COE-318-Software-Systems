package coe318.lab6;

/**
 *
 * @author Winnux Ocampo
 */
public class Resistor {
    // Instance Variables
    private double res;
    private int iD = 1;
    private Node n1, n2;
    private Node [] node = new Node[2];
    
    // Constructor
    public Resistor(double resistance, Node node1, Node node2){
        
        // Checks for any illegal arguments
        if (resistance < 0) {
            throw new IllegalArgumentException("Resistance can't be negative.");
        }
        if (node1 == node2) {
            throw new IllegalArgumentException("Nodes can't be the same.");
        }
        
        res = resistance;
        n1 = node1;
        n2 = node2;
        
        iD++;
    }
    
    // Returns the array of nodes
    public Node[] getNodes(){
        node[0] = n1;
        node[1] = n2;
        return node;
    }
    
    @Override
    public String toString() {
    return "R" + Integer.toString(iD) + " " + n1 + " " + n2 + " " + Double.toString(res);
    }
       
}
