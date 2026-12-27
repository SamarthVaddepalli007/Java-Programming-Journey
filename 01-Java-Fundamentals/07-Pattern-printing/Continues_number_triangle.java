public class Continues_number_triangle {
    public static void main(String[] args) {
        /*
        Write a Java program to print:
            1
            2 3
            4 5 6
            7 8 9 10
        Hint: Numbers should continue, not restart from 1
        */
        int num = 1;
        for(int i = 1; i < 5; i++){
            for(int j = 1; j <= i;j++){    
                System.out.print(num + " ");
                num++;
            }
                System.out.println();   
        }
    }
}
