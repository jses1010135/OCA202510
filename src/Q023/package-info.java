package Q023;
//iven the code fragment:
    //char colorCode = 'y';
    //
    //        switch (colorCode) {
    //            case 'r':
    //                int color = 100;
    //                break;
    //            case 'b':
    //                color = 10;
    //                break;
    //            case 'y':
    //                color = 1;
    //                break;
    //        }
    //        System.out.println(color);
// What is the result?

    //A. It results in a compile time error at line 18.
    //B. It results in a compile time error at line 9
    //C. It prints : 1
    //D. It results in a compile time error at lines at lines 12 and 15.
// Answer: A
// Explanation: The variable 'color' is declared within the scope of each case in the switch