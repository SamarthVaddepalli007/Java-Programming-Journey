public class LogicalOperators {
    public static void main(String[] args) {
        // Logical Operators --> &&, ||
        // Logical Operators are used at expressions

        int a = 5;
        int b = 10;
        int c = 15;

        boolean d = (a < b) && (a < c); 
        System.out.println("The Logical && is used in between a, b, c: " +d);

        boolean e = (a > b) || (a < c);
        System.out.println("The Logical || is used in between a, b, c: " +e);
        
        // Short-circuit evaluation in logical AND (&&):
        // If the first expression is false, Java does not evaluate the second expression.

        // Short-circuit evaluation in logical OR (||):
        // If the first expression is true, Java does not evaluate the second expression.

        // To avoid short-circuit evaluation, we can use & and | with boolean operands.
        // These operators evaluate both expressions.
    }
}
