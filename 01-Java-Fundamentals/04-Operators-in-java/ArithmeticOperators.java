public class ArithmeticOperators {
    public static void main(String[] args) {
        // Operators in java
        // Arithmetic Operators --> +, -, *, /, %, +=, -=, *=, /=, %=, ++,--
        int a = 10;
        int b = 5;

        int c = a + b; //15
        int d = a - b; //5
        int e = a * b; //50
        int f = a / b; //2
        int g = a % b; //0

        System.out.println(c + " , " + d + " , " + e + " , " + f + " , " + g);

        int h = a + 2; 
        h = h + 2; // Since this is okay in CSE

        h += 2; // h = h + 2; --> h = 16
        h -= 2; // h = h - 2; --> h = 14
        h *= 2; // h = h * 2;
        h /= 2; // h = h / 2;
        h %= 2; // h = h % 2;

        System.out.println(h);

        int i = 8;
        i++; // i = i + 1; --> i += 1
        i--; // i = i - 1; --> i -= 1

        System.out.println(i);

        // pre-increment and post-increment / decrement
        int j = 5;
        j++; // Postfix increment
        ++j; // Prefix increment

        // j = 7
        int k = j++; // k = j; j = j + 1; 
        System.out.println(j + " , " +k);
        int l = ++j; // l = j + 1;
        System.out.println(j + " , " +l);
    }
}
