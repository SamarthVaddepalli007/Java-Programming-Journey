public class Do_while {
    public static void main(String[] args) {
        // Iterational statements
        int i = 1;

        do{
            System.out.println(i);
            i++;
        }while(i <= 10);

        // Sum of natural
        int n = 10;
        int j = 1, sum = 0;
        do{
            sum = sum + j;
            j++;
        }while (j <= n); 

        System.out.println("Sum of 10 numbers: " +sum);
        
        // Execute at least once
        int k = 10;

        do{
            System.out.println(k);
        }while(k < 5);

        // Reverse a number
        int number = 12345;
        int rev = 0;

        do{
            rev = rev * 10 + (number % 10);
            number = number / 10;
        }while(number > 0);

        System.out.println("Reversed number: " +rev);
    }
}
