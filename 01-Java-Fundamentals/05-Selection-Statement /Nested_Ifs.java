public class Nested_Ifs {
    public static void main(String[] args) {
        // Selection Statements
        // Nested_If's

        int marks = 80;

        if (marks >= 35){
            if (marks >= 75) {
                System.out.println("Distinction");
            }
            else{
                System.out.println("Pass");
            }
        }
        else{
            System.out.println("Fail");
        }

        // Greatest three numbers
        int a = 10;
        int b = 15;
        int c = 20;

        if (a > b){
            if (a > c){
                System.out.println("A is greater than among three numbers");
            }
            else{
                System.out.println("C is greater than among three numbers");
            }
        }
        else{
            if (b > c)
            {
                System.out.println("B is greater than among three nubmers");
            }
            else{
                System.out.println("C is greater than among three numbers");
            }
        }
    }
}
