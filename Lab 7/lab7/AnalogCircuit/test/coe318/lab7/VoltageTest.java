package coe318.lab7;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author Winnux Ocampo
 */
public class VoltageTest{
    // Instance Variables
    Node n1 = new Node();
    Node n2 = new Node();
    Voltage v = new Voltage (5, n1, n2);
    Node[] nodes = v.getNodes();
    
    public VoltageTest() {
    n1.id = 4;
    n2.id = 0;
    }
    
    @BeforeAll
    public static void setUpClass() {
    }
    
    @AfterAll
    public static void tearDownClass() {
    }
    
    @BeforeEach
    public void setUp() {
    }
    
    @AfterEach
    public void tearDown() {
    }
    
    /**
     * Test of getNodes method, of class Voltage.
     */
    @Test
    public void testGetNodes() {
        System.out.println("getNodes");
        assertArrayEquals(nodes, v.getNodes());
    }

    /**
     * Test of toString method, of class Voltage.
     */
    @Test
    public void testToString() {
        System.out.println("toString");
        String test = v.toString();
        assertTrue(test.equals("V1 4 0 DC 5"));
    }
}
