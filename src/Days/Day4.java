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
//        System.out.println("\n");
//        int choice = 2;
//        switch (choice) {
//            case 1:
//                System.out.println("Start");
//                break;
//            case 2:
//                System.out.println("Pause");
//                break;
//            default:
//                System.out.println("Stop");
//                break;
//        }


                int day = 3;

                switch (day) {
                    case 1:
                        System.out.println("Monday");
                        break;
                    case 2:
                        System.out.println("Tuesday");
                        break;
                    case 3:
                        System.out.println("Wednesday");
                        break;
                    case 4:
                        System.out.println("Thursday");
                        break;
                    case 5:
                        System.out.println("Friday");
                        break;
                    case 6:
                        System.out.println("Saturday");
                        break;
                    case 7:
                        System.out.println("Sunday");
                        break;
                    default:
                        System.out.println("Invalid day");
                        break;
                }

  //-------------------------Basic conditional statements------------------------------------------------/


        double grossIncome = 1_450_000.0;
        String regime = "NEW"; // "NEW" or "OLD"
        double deductions = 120_000.0; // Used only in OLD regime

        // 1. Validate inputs
        if (grossIncome < 0) {
            System.out.println("Invalid gross income.");
            return;
        }

        // 2. Compute taxable income using conditional rules
        double taxableIncome;
        switch (regime.toUpperCase()) {
            case "NEW":
                double newStandardDeduction = 75_000.0;
                taxableIncome = Math.max(0.0, grossIncome - newStandardDeduction);
                break;
            case "OLD":
                double cappedDeductions = Math.min(deductions, 150_000.0);
                taxableIncome = Math.max(0.0, grossIncome - cappedDeductions);
                break;
            default:
                System.out.println("Unknown regime: " + regime);
                return;
        }

        // 3. Progressive slab tax with if-else if
        double tax;
        if (taxableIncome <= 300_000) {
            tax = 0.0;
        } else if (taxableIncome <= 700_000) {
            tax = (taxableIncome - 300_000) * 0.05;
        } else if (taxableIncome <= 1_200_000) {
            tax = 20_000 + (taxableIncome - 700_000) * 0.10;
        } else {
            tax = 70_000 + (taxableIncome - 1_200_000) * 0.20;
        }

        // 4. Conditional rebate & surcharge (ternary for a simple flag)
        if (taxableIncome <= 700_000) {
            tax = 0.0; // Full rebate threshold
        } else if (taxableIncome > 1_000_000) {
            double surchargeRate = (taxableIncome > 2_000_000) ? 0.15 : 0.10;
            tax += tax * surchargeRate;
        }

        String surchargeNote = (taxableIncome > 1_000_000) ? "Applied" : "None";
        System.out.printf("Regime:          %s%n", regime.toUpperCase());
        System.out.printf("Taxable Income:  %.2f%n", taxableIncome);
        System.out.printf("Estimated Tax:   %.2f%n", tax);
        System.out.printf("Surcharge:       %s%n", surchargeNote);
    }
}

