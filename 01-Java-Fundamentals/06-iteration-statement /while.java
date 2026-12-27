public class While {
    public static void main(String[] args) {
        // Iterational statements
        int n = 10;
        int i = 1;
        int sum = 0;
         
        // Sum of 10 natural numbers
        while (i <= n) {
             sum = sum + i;
            i++;
        }

        System.out.println("sum of first 10 natural numbers: " +sum);

        // Counting the total digits in number
        int number = 12345;
        int count = 0;

        while (number > 0) {
            number = number / 10;
            count = count + 1;
        }

        System.out.println("Total number of digits: " +count);

        // Reverse a given numbers
        int digit = 12345;
        int reverse = 0;
        
        while (digit > 0) {
            reverse = reverse * 10 + (digit % 10);
            digit = digit / 10; 
        }
        
        System.out.println("Reversed number: " +reverse);
    }
}
