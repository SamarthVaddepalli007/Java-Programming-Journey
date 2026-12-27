public class Perpendicular_Line_pattern {
    public static void main(String[] args) {
        /*
        Write a Java program to print:
            * * * * *
                *
                *
                *
                *
        Condition:
        ● Number of stars = 5
        ● Use loop
        */

        for(int i = 0; i < 1; i++){
            for(int j = 1; j <= 5; j++){
                System.out.print("* ");
            }
            System.out.println();
            for(int k = i; k < 5 - 1; k++){
                System.out.println("    *");
            }
            
        }

    }   
}
