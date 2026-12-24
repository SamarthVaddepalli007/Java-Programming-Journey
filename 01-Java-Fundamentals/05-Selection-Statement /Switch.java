public class Switch {
    public static void main(String[] args) {
        // Selection Statements
        // Switch Statement
        // switch statements are optimized than else-if ladder 

        int a = 20;
        int b = 10;
        char operator = '+';

        switch(operator){
            case '+':
                System.out.println("Addition of numbers: " +(a+b));
                break;
            
            case '-':
                System.out.println("Subtraction of numbers: " +(a-b));
                break;

            case '*':
                System.out.println("Multiplication of numbers: " +(a*b));
                break;

            case '/':
                System.out.println("Division of numbers: " +(a/b));
                break;

            default :
                System.out.println("Invalid Operator");
                break;
        }

        // Switch has limited use case, it should evaluate to byte, short, int, char, Enumeration.
        // No duplicate cases are allowed.
        // After JDK7 Strings can be used as a expressions in switch.
        // After JDK14 switch is enhances too much.

    }
}
