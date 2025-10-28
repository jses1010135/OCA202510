package Q024;
//Given:
    //private char var; // Instance variable
    //public static void main(String[] args) {
    //    char var1 = 'a'; // Local variable initialized to 'a'
    //    char var2 = var1; // Local variable initialized with the value of var1 ('a')
    //    var2 = 'e'; // Local variable var2 is changed to 'e'. var1 remains 'a'.
    //
    //    Vowel obj1 = new Vowel(); // Creates Vowel object 1. obj1.var is default char ('\u0000') initially.
    //    Vowel obj2 = obj1; // obj2 now refers to the SAME object as obj1.
    //
    //    obj1.var = 'i'; // The 'var' field of the object (referenced by both obj1 and obj2) is set to 'i'.
    //    obj2.var = 'o'; // The 'var' field of the SAME object is changed to 'o'.
    //
    //    System.out.println(var1 + ", " + var2); // Prints the values of local variables var1 and var2
    //    System.out.print(obj1.var + ", " + obj2.var); // Prints the 'var' field from the object referenced by obj1 and obj2
    //}

//A.
    
    //a, e
    //i, o

//B.

    //a, e
    //o, o

//C.

    //e, e
    //i, o

//D.

    //e, e
    //o, o