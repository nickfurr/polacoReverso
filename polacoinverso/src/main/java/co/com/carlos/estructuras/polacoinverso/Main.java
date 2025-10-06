package co.com.carlos.estructuras.polacoinverso;

import java.util.Collection;
import java.util.Collections;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;
import java.util.Stack;

import javax.sound.midi.SysexMessage;

public class Main {
    public static void main(String[] args) {
        //System.out.println("ingrese la expresion");
        //Scanner scanner = new Scanner(System.in);
        //String cadena = scanner.nextLine();

        //String cadena = "a+b*c/d^e";
        String cadena = "((1+2)^3*(2+3))+(4*(3^2))"; 

        LinkedList<Character> lista = new LinkedList<>();
        Queue<Character> result = polacReverse(cadena, new LinkedList(), new Stack(), cadena.length(), 0);
        System.out.println(evaluacionPolaca(15, 0,result, new Stack<Integer>()));
        while (!result.isEmpty()) {
            lista.add(result.poll());
        }
        System.out.println(lista.toString());
        
    }

    public static int evaluacionPolaca(int lenght, int chNow, Queue<Character> tail, Stack<Integer> numericStack ){
        if (chNow == lenght) {
            return numericStack.pop();
        }

        char now = tail.poll();

        if (setImportance(now) > 0) {
            int result = 0;
            System.out.println(numericStack);
            int op2 = numericStack.pop();
            int op1 = numericStack.pop();
            result = operate(op1,op2, now);
            numericStack.push(result);
        } else {
            numericStack.add(Character.getNumericValue(now));
        }
        return evaluacionPolaca(lenght, chNow+1,  tail, numericStack);
    }

    

    private static int operate(int op1, int op2, char now) {
        if (now == '-') {
            return op1 - op2;
        } else if (now == '+') {
            return op1 + op2;
        } else if (now == '*'){
            return op1 * op2;
        } else if (now == '/') {
            return op1 / op2;
        } else if (now == '^') {
            return (int) Math.pow(op1, op2);
        } else{
            System.out.println("kgaste, no existe operando");
            return 0;
        } 
        
    }
       

    public static Queue<Character> polacReverse(String chain, Queue<Character> tail, Stack<Character> stack, int size, int now){
        if (size == now) {
            
            return tail = unStack(tail, stack);
        }
        Character character = chain.charAt(now);
        int chImportance = setImportance(character);
        

            //case of null in stack
            if (stack.isEmpty()) {
                if (chImportance == -1) {
                    tail.add(character);
                } else {
                    stack.add(character);
                }
            } else {
                int stackImportance = setImportance(stack.peek());
                stackImportance = setImportance(stack.peek());
                // caso exponente
                if (stackImportance == chImportance && chImportance == 3) {
                    stack.add(character);
                } else if (chImportance == -1){
                    //caso numerico
                    tail.add(character);
                } else if (stackImportance == chImportance && chImportance != -1){
                    //caso normal (+-)
                    tail = unStack(tail, stack);
                    System.out.println(tail + "caso normal igual signo");
                    System.out.println(character);
                    stack.add(character);
                } else if (chImportance == 4) {
                    tail = unStack(tail, stack);
                } else if (stackImportance < chImportance && chImportance != 0 && chImportance != 4 && stackImportance != 0) {
                    stack.add(character);
                    // caso de mayor prioridad en stack
                } else if (stackImportance > chImportance && chImportance != 0 && chImportance != 4 && stackImportance != 0) {
                    tail = unStack(tail, stack);
                    stack.add(character);
                } else if (chImportance == 0) {
                    stack.add(character);
                } else if (stackImportance == 0) {
                    if (chImportance != -1) {
                        stack.add(character);
                    }
                }
            }
        return polacReverse(chain, tail, stack, size, now+1);

        
    }


    public static Queue<Character> unStack(Queue<Character> tail, Stack<Character> stack){
        if (stack.isEmpty()) {
            return tail;
        // aca si quita las aperturas    
        } else if (stack.peek() == '(') {
            stack.pop();
            return tail;
        }
        tail.add(stack.pop());
        return unStack(tail, stack);
        
    } 

    public static int setImportance(char a){
        switch (a) {
            case '(':
                return 0;
            case '+','-':
                return 1; 
            case '*','/':
                return 2;
            case '^' :
                return 3;
            case ')':
                return 4;
            default:
                return -1;
        }
    }
}