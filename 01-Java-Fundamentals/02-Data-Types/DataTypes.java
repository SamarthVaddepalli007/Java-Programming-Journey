public class DataTypes {
    public static void main(String[] args) {
        //Integer --> byte, short, int, long
        byte b = 5;
        short s = 10;
        int i = 4000;
        long l = 1000000;

        //Real Numbers --> Float, double
        float f = 10.56f; // single precision
        double d = 24.2342344; // double precision

        // character --> char
        char c = 'a';   // 'a' --> integer --> binary --> store in memory     

        // boolean --> True or False
        boolean bool = false;

        // Binary (2), Octal (8), Decimal (10), Hexadecimal (16)
        byte bi = 0b101; // Binary 
        byte oc = 07; // Octal
        byte de = 13; // Decimal
        byte hex = 0xf; // Hexadecimal

        // scientific way to represent double 
        double sci = 6.09e35; // another way to represent double

        System.out.println("Integer values --> " +b+" , "+s+" , "+i+" , "+l);
        System.out.println("Real numbers --> " +f+" , "+d);
        System.out.println("Character values --> " +c);
        System.out.println("Boolean values --> " +bool);
        System.out.println("Number systems --> " +bi+" , "+oc+" , "+de+" , "+hex);
        System.out.println("Scientific representation --> " +sci);
    }

}
