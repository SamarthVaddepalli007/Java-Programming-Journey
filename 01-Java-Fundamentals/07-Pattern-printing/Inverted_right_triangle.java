public class Inverted_right_triangle {
    public static void main(String[] args) {
        /*
        Write a Java program to print:
            * * * * *
            * * * *
            * * *
            * *
            *
        Condition:
        ● Rows = 5
         */

        for(int i = 1; i <= 5; i++){
            for(int j = i; j <= 5; j++){
                System.out.print(" * ");
            }
            System.out.println();
        }
    }
}
