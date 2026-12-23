package coe318.lab6;

/**
 *
 * @author Winnux Ocampo
 */

import java.util.ArrayList;

public class Circuit {
    // Instance Variables
    private static Circuit instance = null;
    private ArrayList<Resistor> resistors;
    
    public static Circuit getInstance() {
        if (instance == null) {
        instance = new Circuit();
        }
        return instance;
    }

    // Constructor
    private Circuit() {
        // Initialize the ArrayList
        resistors = new ArrayList<>();
    }
    
    // Add resistors to the ArrayList
     public void add(Resistor r) {
        resistors.add(r);
     }

    @Override
    public String toString() {
    String resistor = "";
        for (int i = 0; i < resistors.size(); i++) {
        resistor += resistors.get(i).toString() + "\n";
        }
    return resistor;
    }
 
}
