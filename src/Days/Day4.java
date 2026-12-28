package Days;

public class Day4 {
    public static void main(String[] args) {

        //------------------------- Conditional Statement if, if-else, switch -------------------------------------//

        //-------------  If statement------------------//

        /* Syntax
         *  if (expression){
         *   // conditional statement
         *   }*/

        boolean b = true;
        int i = 6;
        // if
        if (i > 5) {
            System.out.println("I is greater than 5.");
        } else {
            System.out.println("I is not greater than 5.");
        }
    //------------------------------------------------------//
        //Odd or even
        if (i % 2 ==0)
            System.out.println("i is even\n");
         else
            System.out.println("I is odd\n");   //-------------------------------------------------------//
        //----- if-else-if ladder
         int age = 55;

        if (age > 80) {
            System.out.println("You are very old");
        }
        else if (age > 60) {
            System.out.println("You are old");
        }
        else if (age > 40) {
            System.out.println("You are becoming old");
        }
        else if (age > 20) {
            System.out.println("You are young");
        }
        else {
            System.out.println("You are a child");
        }

//---------------------switch statements--------------------------//

        int choice = 2;
        switch (choice) {
            case 1: System.out.println("Start"); break;
            case 2: System.out.println("Pause"); break;
            default: System.out.println("Stop");
        }

    }
}
