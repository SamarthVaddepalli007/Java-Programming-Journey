public class BitwiseOperator {
    public static void main(String[] args) {
        // Bitwiase Operators --> &, |, ^, ~, <<, >>, >>>, &=, |=, ^=, ~=, <<=, >>=, >>>=
        // Bitwiase Operators are also known as Bit Manuplation Operators

        int a = 2; // 10 --> 00000000 00000000 00000000 00000010
        int b = 3; // 11 --> 00000000 00000000 00000000 00000011
        int c = a & b; // 10 --> 2
        int d = a | b; // 11 --> 3
        int e = a ^ b; // 01 --> 1
        int f = ~a; // 11111111 11111111 11111111 11111101 --> -3

        System.out.println("The bitwise & operation perfrom on a and b: " +c);
        System.out.println("The bitwise | operation perfrom on a and b: " +d);
        System.out.println("The bitwise ^ operation perfrom on a and b: " +e);
        System.out.println("The bitwise ~ operation perfrom on a and b: " +f);

        // Shift Operations 
        // Shift operation can be perfromed on the int and long
        int g = 1; //  00000000 00000000 00000000 00000001
        g = g << 30;// 01000000 00000000 00000000 00000000

        System.out.println("The bitwise left shit (<<) operation perfroms on the g: " +g);

        int h = 1;
        h = h << 32; // when shifting more than the limit of int then h = h % 32 so 32 % 32 = 0
        
        System.out.println("Shifting out of range of int: " +h); // h << 0 no shift

        // Right shift (>>) (>>>)
        // (>>) this shift is known as smart shift 
        // (>>>) this shift is known as dumb shift
        byte i = 64;
        i = (byte)(i >> 2); // When shift is perfromed on byte or short it automatically type promotes

        System.out.println("The Bitwiase right shift is perfromed on the i: " +i);

        byte j = 64;
        j = (byte)(j >> 1);
        
        System.out.println("The bitwise right shift with zero is perfromed on the j: " +j);
    }

}
