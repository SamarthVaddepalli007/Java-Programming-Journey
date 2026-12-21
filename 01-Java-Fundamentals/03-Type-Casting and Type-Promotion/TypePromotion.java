public class TypePromotion {
    public static void main(String[] args) {
         byte b = 42;
         short s = 1024;
         char c = 'a';
         float f = 5.67f;
         int i = 50000;
         double d = .1234;
        
         double  result = (f * b) + (i / c) - (d * s);

         //f *  b -->float 
         //i / c --> int 
         //d * s --> double

        //float + integer -->float - double --> double

         System.out.println((f * b) + " + " + (i / c) + " - " + (d * s));
         System.out.println("result: "+ result);
    }
}
