package Days;

public class Day3 {
    public static void main(String[] args) {
        //===== OPERATORS IN JAVA =====//

//-----------------------------------------------------------------------------------------------------//


        //~~~~~~  Arithmetic Operator -->  +, -, *, /, %, +=, -=, *=, /=, %=, --, ++ ~~~~~~//
        int a = 10;
        int b = 20;

        int c = a + b;  // 30
        int d = b - a;  // 10
        int e = a * b;  // 200
        int f = b / a;  // 2
        int g = b % a;  // 0

        System.out.println(c + " , " + d + " , " + e + " , " + f + " , " + " , " + g + "\n");

        int h = a + 2;  //12

        h += 2; // h = h + 2 --> 12 + 2 = 14
        h -= 2;// h = h - 2 --> 12 - 2 = 10
        h *= 2; // h = h * 2 --> 12 * 2 = 24
        h /= 2; // h = h / 2 --> 12 / 2 = 6
        h %= 2; // h = h % 2 --> 12 % 2 = 0

        //---  Increment and Decrement operator ---//

        // Post increment
        int i = 6;
        System.out.println(i);
        int k = i++;  // l = i; l = l + 1
        System.out.println("Post Increment: " + k);
        System.out.println(i);
        int l = i--;  // l = i; l = l - 1
        System.out.println("Post Decrement: " + l + "\n");

        //Pre Increment
        //  ++i;   // i + 1 --> i+=1
        //  --i;   // i + 1 --> i+=1

        int j = 12;
        System.out.println(i);
        int m = ++j;  // k = j + 1;
        System.out.println("Pre  Increment: " + m);
        System.out.println(i);
        int n = --j;  // k = j -1
        System.out.println("Pre Decrement: " + n + "\n");

//-----------------------------------------------------------------------------------------------//


        //~~~~~~~ Assignments Operators --> ==, !=, >, <, <=, >=  ~~~~~~~//

        int p = 5;
        int q = 10;

        // == compare two value if both are equal then true else false
        boolean r = (p == q);
        System.out.println(r); //false

        // != compare two value if both are equal then flase else true
        boolean s = (p != q);
        System.out.println(s); //true

        // <,> greater than and lesser than
        boolean t = (p > q);
        System.out.println(t);  //false

        boolean u = (p < q);
        System.out.println(u);  //true

        // >=, <= greater than or equal to or lesser than equal to
        boolean v = (p >= q);
        System.out.println(v);  //false

        boolean w = (p <= q);
        System.out.println(w + "\n");  //true


//---------------------------------------------------------------------------------------------------------------//

        //~~~~~~~ Bitwise Operators  -->  &, |, ^, ~, >>, <<, >>>, &=, |=, ^=, >>=, <<=, >>>=  ~~~~~~~//
        int x = 2;          // 10 --> 00000000 00000000 00000000 00000010
        int y = 3;          // 11 --> 00000000 00000000 00000000 00000011
        int z =  (x & y);   // 10 --> 2
        int z1 = (x | y);   // 11 --> 3
        int z2 = (x ^ y);   // 01 --> 1
        int z3 = ~x;        // 11111111 11111111 11111111 11111101  --> -3

        System.out.println("& : " + (x & y) + " === " + " | : " + (x | y) + " === " + " ^ : " + (x ^ y) + " === " + " ~ : " + (~x) + " " + (~y));

        // Shift operations

        //Left shift
        int b2 = 1;      // 00000000 00000000 00000000 00000001  --> 1
        b2 = b2 << 33;   //  b2 = b2 << 33 == g << 1 //
        //b2 = (byte)b2 << 1;
        System.out.println(b2 + " \n");

        byte a5 = 5;
        int te = ~a5;
        System.out.println(te + "\n");

        //Right shift
        byte h2 = 1;
        h2 = (byte) (h2 >> 1);  // 00000010 --> 2


        //            byte a7 = -4;
        //            int res= a7 >>> 1;
        //            System.out.println(res);

 //-------------------------------------------------------------------------------------------//

        //------- Logical Operator  &&, || ------------//


        int lo1 = 5;
        int lo2 = 10;
        int lo3 = 15;

        boolean lor1 = (lo1 < lo2) && (lo1 < lo3);
        boolean lor2 = (lo1 < lo2) || (lo1 > lo3);
        System.out.println(lor1);   // true
        System.out.println(lor2 + "\n");   // true

//-----------------------------------------------------------------------------------------//\

        //---------Asignment operator--------------//

        int v4 = 5; // 4 is assigned to v1
        a = b = c = 10;
        System.out.println(a + " " + b + " " + c );

    }
}
