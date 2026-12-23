package coe318.lab7;

/**
 *
 * @author Winnux Ocampo
 */
public interface UserInterface {
    /**
     *Start the program.
     */
    public void Start();
    /**
     * Display starting statement.
     */
    public void Display();
    /**
     * Reads the user input.
     */
    public void Run();
    /**
     * Ends the program.
     */
    public void end();
    /**
     * Display the circuit in 
     * a more detailed way.
     */
    public void spice();
}