public class TypeCasting {
    public static void main(String[] args) {
        //Implicit Converison 
        //It is also known as Widening Converison
        //(Byte to Int)
        byte b = 34;
        int i = b;

        System.out.println("After Converting Byte to Int: "+i); // 34

        // Character to int
        char c = 'c';
        int j = c;
        
        System.out.println("After Converting Char to  Int: "+j); //99

        //Explicit Converison
        //It is also known as Narrowing Converison
        int k = 300;
        byte  bi = (byte) k; // 300 % 256 --> 44

        System.out.println("After Converting Int to Byte (Explicitly): "+bi);

        //Truncating Converison
        //It can be considered as a part of the Narrowing Conversion
        float f = 34.4323f;
        int m = (int) f;

        System.out.println("After Converting Float to Int (Truncating): "+m);

        //Boolean to any data type
        //These conversions are not possible
    }

    
}
