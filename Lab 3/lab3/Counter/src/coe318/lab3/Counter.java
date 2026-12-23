/**
 *
 * @author Winnux Ocampo
 */
package coe318.lab3;
public class Counter {
    //Instance variables here
    private int counter = 0;
    private int mod = 0;
    private int dig = 0;
    private Counter l;
    
    public Counter(int modulus, Counter left) {
        mod = modulus;
        l = left;
    }

    /**
     * @return the modulus
     */
    public int getModulus() {
        return mod;
    }

    /**
     * Returns the Counter to the left attached to this
     * Counter.  Returns null if there is no Counter
     * to the left.
     * @return the left
     */
    public Counter getLeft() {
    if (l != null){
    return l;
    } else {
    return null;
    }
    
    }

    /**
     * @return the digit
     */
    public int getDigit() {
    return dig;
    }

    /**
     * @param digit the digit to set
     */
    public void setDigit(int digit) {
    dig = digit;
    }

    /**
     * Increment this counter.  If it rolls over,
     * its left Counter is also incremented if it
     * exists.
     */
    public void increment() {
    if (dig < mod - 1) {
    dig += 1;
    } else {
    dig = 0;
    
    // Check if left Counter exists, if so then increment it
    if (l != null){
    counter += 1;
    l.setDigit(counter);
    
    // Check for end of left counter
    if (l.getDigit() > l.getModulus()-1){
    l.setDigit(0);
    counter = 0;
    }
    }
    
    }
    
    }

    /** Return the count of this Counter combined
     * with any Counter to its left.
     *
     * @return the count
     */
    public int getCount() {
    if (counter > 0){
    return (dig + mod) * counter;
    } else {
    return dig;
    }
    }

    /** Returns a String representation of the Counter's
     * total count (including its left neighbour).
     * @return the String representation
     */
    @Override
    public String toString() {
        //DO NOT MODIFY THIS CODE
        return "" + getCount();
    }

}
