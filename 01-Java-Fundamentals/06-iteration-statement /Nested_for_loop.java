public class Nested_for_loop {
    public static void main(String[] args) {
        // Iterational statements
        // Nested for loops

        for(int i = 1; i <= 5; i++){
            for(int j = 1; j <= i; j++){
                System.out.print(" * ");
            }
            System.out.println();
        }

        System.out.println();

        for(int i = 1; i <= 5; i++){
            for(int j = i; j < 5; j++){ // this is important for space creation
                System.out.print(" ");   
            }    
            for(int k = 1; k <= i; k++){
                System.out.print("*");
            }
            
            System.out.println( );
        } 
    }
}
