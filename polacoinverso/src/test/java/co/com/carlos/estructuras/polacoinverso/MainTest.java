import org.junit.jupiter.api.Test;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;
import static org.junit.jupiter.api.Assertions.*;

package co.com.carlos.estructuras.polacoinverso;




class MainTest {

    @Test
    void testSetImportance() {
        assertEquals(0, Main.setImportance('('));
        assertEquals(1, Main.setImportance('+'));
        assertEquals(1, Main.setImportance('-'));
        assertEquals(2, Main.setImportance('*'));
        assertEquals(2, Main.setImportance('/'));
        assertEquals(3, Main.setImportance('^'));
        assertEquals(4, Main.setImportance(')'));
        assertEquals(-1, Main.setImportance('a'));
        assertEquals(-1, Main.setImportance('1'));
    }

    @Test
    void testUnStackEmptyStack() {
        Queue<Character> tail = new LinkedList<>();
        Stack<Character> stack = new Stack<>();
        Queue<Character> result = Main.unStack(tail, stack);
        assertTrue(result.isEmpty());
    }

    @Test
    void testUnStackNonEmptyStack() {
        Queue<Character> tail = new LinkedList<>();
        Stack<Character> stack = new Stack<>();
        stack.push('+');
        stack.push('*');
        Queue<Character> result = Main.unStack(tail, stack);
        assertEquals(2, result.size());
        assertTrue(result.contains('*'));
        assertTrue(result.contains('+'));
    }

    @Test
    void testPolacReverseSimpleExpression() {
        String expr = "a+b";
        Queue<Character> result = Main.polacReverse(expr, new LinkedList<>(), new Stack<>(), expr.length(), 0);
        // Expected output: [a, b, +] (in postfix)
        LinkedList<Character> output = new LinkedList<>();
        while (!result.isEmpty()) {
            output.add(result.poll());
        }
        assertEquals("[a, b, +]", output.toString());
    }

    @Test
    void testPolacReverseWithParentheses() {
        String expr = "(a+b)*c";
        Queue<Character> result = Main.polacReverse(expr, new LinkedList<>(), new Stack<>(), expr.length(), 0);
        // Expected output: [a, b, +, c, *]
        LinkedList<Character> output = new LinkedList<>();
        while (!result.isEmpty()) {
            output.add(result.poll());
        }
        assertEquals("[a, b, +, c, *]", output.toString());
    }

    @Test
    void testPolacReverseComplexExpression() {
        String expr = "a+b*c";
        Queue<Character> result = Main.polacReverse(expr, new LinkedList<>(), new Stack<>(), expr.length(), 0);
        // Expected output: [a, b, c, *, +]
        LinkedList<Character> output = new LinkedList<>();
        while (!result.isEmpty()) {
            output.add(result.poll());
        }
        assertEquals("[a, b, c, *, +]", output.toString());
    }

    @Test
    void testPolacReverseWithExponent() {
        String expr = "a^b+c";
        Queue<Character> result = Main.polacReverse(expr, new LinkedList<>(), new Stack<>(), expr.length(), 0);
        // Expected output: [a, b, ^, c, +]
        LinkedList<Character> output = new LinkedList<>();
        while (!result.isEmpty()) {
            output.add(result.poll());
        }
        assertEquals("[a, b, ^, c, +]", output.toString());
    }
}