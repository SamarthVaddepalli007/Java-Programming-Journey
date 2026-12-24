public class If {
    public static void main(String[] args) {
        // Selection Statements
        // Normal If - else
        
        int a = 5;
        int b = 7;

        // Compare two numbers
        if (a > b) {
            System.out.println("a is greater than b ");
        }
        else{
            System.out.println("a is less than b ");
        }

        // Check even or odd
        if (a % 2 == 0){
            System.out.println("a is an even number");
        }
        else{
            System.out.println("a is an odd number");
        }

        // Check positive or negative 
        if (b >= 0){
            System.out.println("b is the positive number");
        }
        else{
            System.out.println("b is the negative number");
        }

    }
}

