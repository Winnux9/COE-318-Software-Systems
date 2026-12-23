package coe318.lab7;

import java.util.ArrayList;
/**
 * Circuit holds all the resistors
 * and voltages of the circuit.
 *
 * @author Winnux Ocampo
 */
public class Circuit {
    // Instance Variables
    private static Circuit instance = null;
    private ArrayList<Resistor> resistors;
    private ArrayList<Voltage> voltages;
    
  /**
    * Returns the instance of the circuit class if possible.
    * @return the instance
    */
    public static Circuit getInstance() {
        if (instance == null) {
        instance = new Circuit();
        }
        return instance;
    }

  /**
   * Initializes the ArrayLists
   */
    public Circuit() {
        // Initialize the ArrayList
        resistors = new ArrayList<>();
        voltages = new ArrayList<>();
    }
   
  /**
   * Adds the resistor to the ArrayList
   */
     public void addR(Resistor r) {
        resistors.add(r);
    }
  
  /**
   * Adds the voltage to the ArrayList
   */
     public void addV(Voltage v) {
        voltages.add(v);
    }
     
  /**
   * Returns a String representation of
   * <em>this</em> in the format:
   * <pre>
   * R n1 n2 Resitance V n1 n2 Voltage
   * </pre>
   * @return the String representation.
   */
    @Override
    public String toString() {
    String resistor = "";
    String voltage = "";
    
    int j = 0;
    do{
        if (resistors.size() > 0)
        for (int i = 0; i < resistors.size(); i++) {
        resistor += resistors.get(i).toString();
        }
    
        if (voltages.size() > 0)
        for (int i = 0; i < voltages.size(); i++) {
        voltage += voltages.get(i).toString();
        }
        j = 1;
        
        }while(j < 1);
    return resistor + voltage;
    }
}
