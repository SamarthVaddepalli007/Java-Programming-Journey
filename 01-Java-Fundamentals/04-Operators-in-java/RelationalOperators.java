public class RelationalOperators {
    public static void main(String[] args) {
        // Relational Operators --> ==, !=, >, <, >=, <=
        int a = 10;
        int b = 5;

        boolean c = (a == b); // false
        boolean d = (a != b); // true
        boolean e = (a > b); // true
        boolean f = (a < b); // false
        boolean g = (a <= b); // false
        boolean h = (a >= b); // true

        System.out.println("a and b both are equal: " +c);
        System.out.println("a and b both are not equal: " +d);
        System.out.println("a is greater than b: " +e);
        System.out.println("a is less than b: " +f);
        System.out.println("a is less than or equal to b: " +g);
        System.out.println("a is greater than or equal to b: " +h);
    }
}
