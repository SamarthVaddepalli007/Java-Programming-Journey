public class Else_If_ladder {
    public static void main(String[] args) {
        // Selection Statements
        // If - Else - If Ladder

        int percentage = 40;

        if (percentage >= 80){
            System.out.println("Distinction");
        }
        else if (percentage >= 60) {
            System.out.println("First class");
        }
        else if (percentage >= 40) {
            System.out.println("Pass");
        }
        else{
            System.out.println("Fail");
        }
    }
}
