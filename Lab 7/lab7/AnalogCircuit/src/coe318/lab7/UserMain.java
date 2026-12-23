package coe318.lab7;

/**
 *
 * @author Winnux Ocampo
 */

import java.util.Scanner;
import java.util.ArrayList;

public class UserMain implements UserInterface {
    // Instance variables
    private Scanner user = new Scanner(System.in);
    String userInput;
    String[] split;
    double res;
    private ArrayList<Object> circuit = new ArrayList<>();

  /**
   * Starts the Program.
   */
    @Override
    public void Start() {
        Display();
        Run();
    }

  /**
   * Display starting statement.
   */
    @Override
    public void Display() {
        System.out.println("Enter components of your electric circuit:");
    }
    
  /**
   * Reads the user input.
   */
    @Override
    public void Run() {
        
        int i = 0;
        while (i == 0){
        // user input
        userInput = user.nextLine();
        
        // Use if statements depending on what user inputs.
        if (userInput.equals("end")){
        end();
        i = 1;
        } else if (userInput.equals("spice")){
        System.out.print("\n");
        spice();
        } else if (userInput.startsWith("r")){
        
        split = userInput.split(" ");
        Node N1 = new Node();
        Node N2 = new Node();
        
        N1.id = Integer.parseInt(split[1]);
        N2.id = Integer.parseInt(split[2]);
        res = Double.parseDouble(split[3]);
        Resistor R = new Resistor(res, N1, N2);
        circuit.add(R);
        } else if (userInput.startsWith("v")){
        
        split = userInput.split(" ");
        Node N1 = new Node();
        Node N2 = new Node();
        
        N1.id = Integer.parseInt(split[1]);
        N2.id = Integer.parseInt(split[2]);
        res = Double.parseDouble(split[3]);
        Voltage V = new Voltage(res, N1, N2);
        circuit.add(V);
        } else {
        System.out.println("Components entered are incorrect. Please enter a compand or the 4 circuit properties.");
        } 
        }
    }

  /**
   * Ends the program.
   */
    @Override
    public void end() {
        System.out.println("All Done.");
    }

  /**
   * Display toString representation of
   * resistors and resistance.
   */
    @Override
    public void spice() {
        for (Object spice: circuit){
            System.out.println(spice);
        }
        System.out.print("\n");
    }
   
  /**
   * main () method to read and
   * interpret input from user.
   */
    public static void main(String[] args) {
    UserMain uM = new UserMain();
    uM.Start();
  }
}
