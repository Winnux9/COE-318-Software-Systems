package coe318.lab7;
/**
 * Resistor consists of its two nodes and resistor value.
 * It is a non-polarized component (order does not matter).
 *
 * @author Winnux Ocampo
 */
public class Resistor {
    // Instance Variables
    private double res;
    private int iD;
    private static int counter = 1;
    private Node n1, n2;
    private Node [] node = new Node[2];
    
  /**
   * Construct a Resistor given its
   * resistance, first node, and second node.
   * @param resistance The resistance
   * @param node1 The first node
   * @param node2 The second node
   */
    public Resistor(double resistance, Node node1, Node node2){
        
        // Checks for any illegal arguments
        if (resistance < 0) {
            throw new IllegalArgumentException("Resistance can't be negative.");
        }
        if (node1 == node2) {
            throw new IllegalArgumentException("Nodes can't be the same.");
        }
        
        if (node1 == null || node1 == null) {
            throw new IllegalArgumentException("Wrong node assigment.");
        }
        
        res = resistance;
        n1 = node1;
        n2 = node2;
        
        iD = counter;
        counter++;
    }
    
   /**
    * Returns both the nodes.
    * @return the nodes
    */
    public Node[] getNodes(){
        node[0] = n1;
        node[1] = n2;
        return node;
    }
    
  /**
   * Returns a String representation of
   * <em>this</em> in the format:
   * <pre>
   * R id n1 n2 Resistance
   * </pre>
   * @return the String representation.
   */
    @Override
    public String toString() {
    return "R" + this.iD + " " + n1 + " " + n2 + " " + Double.toString(res);
    }
       
}
