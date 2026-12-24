public class Nested_switch {
    public static void main(String[] args) {
        // Selection Statement
        // Nested Switch

        int category = 1;
        int item = 1;

        switch (category) {
            case 1:
                switch(item)
                {
                    case 1:
                        System.out.println("Pizza");
                        break;
                }
                break;

            case 2:
                switch(item)
                {
                    case 1:
                        System.out.println("Burger");    
                        break;
                }
                break;

            case 3:
                switch (item) {
                    case 1:
                        System.out.println("Drinks");
                        break;
                }
                break;
        
            default:
                System.out.println("Invalid category");
                break;
        }

    }
}
