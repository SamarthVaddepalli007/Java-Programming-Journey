public class Piramid_pattern {
    public static void main(String[] args) {
        /*
        Write a Java program to print:
                *
               * *
              * * *
             * * * *
            * * * * *
        Condition:
        ● Rows = 5
        ● Maintain proper spacing
         */
        for(int i = 1; i <= 5; i++){
            for(int j = i; j < 5; j++){
                System.out.print(" ");
            }
            for(int k = 1; k <= i; k++){
                System.out.print("* ");    
            }
            System.out.println();
        }
    }
}
