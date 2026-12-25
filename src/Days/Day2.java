package Days;

public class Day2 {
    public static void main(String[] args) {
        float f7 = 0.7f;
        System.out.printf("%.20f%n\n", f7);

        //------Implicit Type conversion------//
        // Here the compiler converts the datatype cause the destination datatype
        // is wider (more bits) than the initial datatype
        byte b4 = 24;
        int i5 = b4;
        System.out.println(i5 + "\n");

        char c1 = 'a';
        int i1 = c1;
        System.out.println(i1 + "\n"); //ASCCI value of a = 97

        //-----Explicit Type conversion------//
        //Here the compiler does convert the datatype on its
        // own but we have to write a set of steps to forcefully convert
        int a = 300;
        byte b1 = (byte) a;
        System.out.println(b1 + "\n"); //{300 % 253 = 44}  The output is 44 because byte range is 255 values(bits)


        //-----Truncating Conversions-----//
        float f2 = 3.15f;
        int i2 = (int) f2;
        System.out.println(i2 + "\n"); //Here the output will be 3 because since we told the compiler
        // to force convert the datatype it considers the integer part and excludes the decimal part

        //Boolean To anyother Datatype
        //        boolean bool = true;
        //        int g = (int)bool;   this is not possible

        //===== Rules of Type Promotion  ======//
        //  -> Byte, short, char values are promoted automatically to int
        //  -> if one operand is long then the entire expression will become long
        //  -> If one operand is float then the entire expression will become float
        //  -> If one operand is double then the entire expression will become double


        byte b3 = 50;
        b3 = (byte) (b3 * 6);//This is because the product value is larger than the range of byte
        System.out.println(b3 + "\n\n");


        // ========  Expression ====== //
         byte b = 42;
         char c = 'a';
         short s = 1024;
         int i = 50000;
         float f = 5.64f;
         double d = .1234;


         double result = (f * b) + (i / c) - (d * s);

         //(f * b) -->  float  |float + integer --> float|
         //(i / c) -->  int    |integer / char  --> integer |
         //(d * s) --> double  |double * short  --> double|

        // float + integer --> float - double --> double

        System.out.println((f * b) + " + " + (i / c) + " - " + (d * s));
        System.out.println("Result = " + result);
    }
}
