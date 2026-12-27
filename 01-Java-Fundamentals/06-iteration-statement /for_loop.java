public class for_loop {
    public static void main(String[] args) {
        // Iterational statements
        // for loop

        // Write a program using a for loop that takes a number n as input and 
        // calculates the sum of all even numbers from 1 to n.
        int n = 10, sum = 0;

        for(int i = 1; i <= n; i++)
        {
            if(i % 2 == 0)
            {
                sum = sum + i;
            }
        }
          System.out.println("sum: "+sum);
        
        // Write a Java program using a for loop to calculate the factorial of a given number.

        int num = 5;
        int factorial = 1;
        
        for (int i = 1; i <= num; i++){
           factorial = factorial * i;
        }
        System.out.println("Factorial is: "+factorial);


    }
}
