package com;

import java.util.Stack;

public class Tester {

    public static int calculate(int op1, String opr, int op2) {
        switch(opr) {
            case "+": return op1 + op2;
            case "-": return op1 - op2;
            case "*": return op1 * op2;
            case "/": return op1 / op2;
            case "%": return op1 % op2;
            case "$": return (int)Math.pow(op1, op2);
        }
        return 0;
    }
    public static int postfixEvaluate(String postfix) {
        Stack<Integer> st = new Stack<>();
        String[] tokens = postfix.split(" ");

        for (String token : tokens) {
            if (token.matches("-?\\d+")) {
                st.push(Integer.parseInt(token));
            } else {
                int op2 = st.pop();
                int op1 = st.pop();
                int res = calculate(op1, token, op2);
                st.push(res);
            }
        }
        return st.pop();
    }

    public static int prefixEvaluate(String prefix) {
        Stack<Integer> st = new Stack<>();
        String[] tokens = prefix.split(" ");

        for (int i = tokens.length - 1; i >= 0; i--) {
            String token = tokens[i];

            if (token.matches("-?\\d+")) {
                st.push(Integer.parseInt(token));
            } else {
                int op1 = st.pop();
                int op2 = st.pop();
                int res = calculate(op1, token, op2);
                st.push(res);
            }
        }
        return st.pop();
    }

    public static void main(String[] args) {

        String postfix = "10 20 + 5 *";
        System.out.println("Postfix = " + postfix);
        System.out.println("Result = " + postfixEvaluate(postfix));

        String prefix = "* + 10 20 5";
        System.out.println("Prefix = " + prefix);
        System.out.println("Result = " + prefixEvaluate(prefix));
    }
}