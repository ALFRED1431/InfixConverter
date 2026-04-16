import java.util.Stack;

public class InfixConverter {

    static int precedence(char op) {
        if (op == '+' || op == '-') return 1;
        if (op == '*' || op == '/') return 2;
        if (op == '^') return 3;
        return 0;
    }

    static String toPostfix(String infix) {
        Stack<Character> stack = new Stack<>();
        StringBuilder output = new StringBuilder();

        for (char ch : infix.toCharArray()) {
            if (ch == ' ') continue;

            if (Character.isLetterOrDigit(ch)) {
                output.append(ch);

            } else if (ch == '(') {
                stack.push(ch);

            } else if (ch == ')') {
                while (!stack.isEmpty() && stack.peek() != '(')
                    output.append(stack.pop());
                if (!stack.isEmpty()) stack.pop(); // discard '('

            } else { // operator
                while (!stack.isEmpty() && precedence(stack.peek()) >= precedence(ch))
                    output.append(stack.pop());
                stack.push(ch);
            }
        }

        while (!stack.isEmpty())
            output.append(stack.pop());

        return output.toString();
    }

    static String toPrefix(String infix) {
        // Step 1: reverse
        String reversed = new StringBuilder(infix).reverse().toString();

        // Step 2: swap parentheses
        StringBuilder swapped = new StringBuilder();
        for (char ch : reversed.toCharArray()) {
            if      (ch == '(') swapped.append(')');
            else if (ch == ')') swapped.append('(');
            else                swapped.append(ch);
        }

        // Step 3: apply postfix, Step 4: reverse result
        return new StringBuilder(toPostfix(swapped.toString())).reverse().toString();
    }

    public static void main(String[] args) {
        String[] expressions = {
            "A+B*C",
            "(A+B)*C",
            "A+B*C-D/E",
            "(A+B)*(C-D)"
        };

        System.out.printf("%-16s %-16s %-16s%n", "Infix", "Postfix", "Prefix");
        System.out.println("-".repeat(50));

        for (String expr : expressions) {
            System.out.printf("%-16s %-16s %-16s%n",
                expr, toPostfix(expr), toPrefix(expr));
        }
    }
}