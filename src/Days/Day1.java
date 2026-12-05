/*   */


package Days;

public class Day1 {
    public static void main(String[] args) {
        //Integers --> byte, short, int, long
        byte b = 5;  // decimal
        //byte b = 0b0100;  // binary value of 4. add prefix 0b to use this
        //byte b = 05;  octal representation (0-7) add a prefix 0
        //byte b = 0x;  hexadecimal prefix 0X --> 0-9 , (A=10, B=11, C=12, D=13, E=14, F=15)
        short s = 10;
        int i = 20;
        long l = 30;

        //Real Numbers
        float f = 1.24f;
        double d = 35.154;  // Standard way
        //double d = 6.023e23 (6.023 * 10^23)

        // Character
        char c = 'C';

        //Boolean
        boolean bl = true;


        System.out.println("Integers Value --> " + b + " , " + s + " , " + i + " , " + l);
        System.out.println("Floating Value --> " + f + " , " + d);
        System.out.println("Character Value --> " + c);
        System.out.println("Boolean Value --> " + bl);
        //System.out.println("b1 value --> " + b1);

/*
        //Ternary Operator//
        int a =5;
        int b= 10;
        boolean result = (a>=b) ? true : false;
        System.out.println(result);
*/
    }

}
