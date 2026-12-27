
public class Square_pattern {
    public static void main(String[] args) {
        // Star printing 
        /*
        Write a Java program to print the following pattern:
            * * * *
            * * * *
            * * * *
            * * * *
        Condition:
        ● Use loops only
        ● Number of rows = 4
        ● Number of columns = 4
         */

        for(int i = 0; i < 4; i++){
            for(int j = 0; j < 4; j++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }    
}
