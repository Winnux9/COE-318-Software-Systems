package coe318.lab7;
/**
 * Voltage consists of its two nodes and resistance value.
 * It is a polarized component (order matters).
 *
 * @author Winnux Ocampo
 */
public class Voltage {
    // Instance Variables
    private double vol;
    private int iD;
    private static int counter = 1;
    private Node n1, n2;
    private Node [] node = new Node[2];
    
  /**
   * Construct a Voltage given its
   * voltage, first node, and second node.
   * @param voltage The voltage
   * @param node1 The first node
   * @param node2 The second node
   */
    public Voltage(double voltage, Node node1, Node node2){
        
        // Checks for any illegal arguments
        if (node1 == node2) {
            throw new IllegalArgumentException("Nodes can't be the same.");
        }
        
        if (node1 == null || node1 == null) {
            throw new IllegalArgumentException("Wrong node assigment.");
        }
        
        vol = voltage;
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
   * V id n1 n2 DC Voltage
   * OR
   * V id n1 n2 DC -Voltage
   * </pre>
   * @return the String representation.
   */
    @Override
    public String toString() {
        if (this.n1.id < this.n2.id) {
            return "V" + Integer.toString(iD) + " " + n1 + " " + n2 + " DC -" + Double.toString(vol);
        } else {
            return "V" + Integer.toString(iD) + " " + n1 + " " + n2 + " DC " + Double.toString(vol);
        }
    }
       
}
