
// Part 1, Day 1: History of Java, variables, data types, type casting

//  A short history
//  1991: James Gosling and a team at Sun Microsystems start the project, first called Oak.
//  1995: renamed Java, and the first public release follows. Java 1.0 comes in January 1996.
//  2010: Oracle completes its purchase of Sun, so Oracle now owns Java.
//  Main idea: "Write Once, Run Anywhere." Code is compiled to bytecode, and any machine with a JVM can run it.
//  LTS (long-term support) versions are the ones companies use: 8, 11, 17, 21 and 25. A new version comes out every 6 months, but only LTS versions get years of support. Most job postings mention Java 8, 11 or 17.

// Variables
// Avariable is a named box that holds a value of one fixed type
/*
    int age = 22;         // declare and assign
    double price;         //declaration
    price = 99.9;         // assign later
    int a=1, b=2, c=3;    // Several of the same type

    Rules for names

    Letters, digits, _ and $, and they can't start with a digit
    Case-sensitive: Age and age are different
    Can't be a keyword (class, int, for, and so on)

    Naming conventions (not enforced, but everyone follows them)

    What    	    Style   	        Example
    Variables and   camelCase           totalMarks, calculateBonus()
    methods		
    Classes	        PascalCase	        BankAccount
    Constants	    UPPER_SNAKE_CASE	MAX_SIZE

    3. Data types

    Java has 8 primitive types:

    Type	Size	    Range / values	        Example
    byte	1 byte	    -128 to 127	byte        b = 100;
    short	2 bytes	    -32,768 to 32,767	    short s = 20000;
    int	    4 bytes	    about ±2.1 billion	    int i = 50000;
    long	8 bytes	    about ±9.2 × 10¹⁸	    long l = 3000000000L;
    float	4 bytes	    about 7 decimal digits	float f = 3.14f;
    double	8 bytes	    about 15 decimal digits	double d = 3.14;
    char	2 bytes	    one Unicode character	char c = 'A';
    boolean	not fixed	true or false	        boolean ok = true;

    long big = 3000000000;      // error: number is too large for int
    long big = 3000000000L;     // needs L

    float f = 3.14;             // error: 3.14 is a double
    float f = 3.14f;            // needs f

    char c = 'A';               // single quotes: one character
    String s = "A";             // double quotes: text

    int binary = 0b1010;         // 10
    int hex = 0xFF;              // 255
    int million = 1_000_000;     // underscores for readability

    Type casting

    Widening (automatic): a smaller type goes into a bigger one, and nothing is lost.

    byte → short → int → long → float → double
                char → int

    int i = 100;
    long l = i;           // fine
    double d = i;         // 100.0

    Narrowing (manual): a bigger type goes into a smaller one. You must write the cast, and you accept the risk.


    double d = 9.99;
    int i = (int) d;          //  9: the decimal part is cut, not rounded
    int j = (int) -3.99;      // -3: cut toward zero

    int big = 130;
    byte b = (byte) big;      // -126: value wraps around

    For rounding, use Math.round(9.99), which gives 10

    char and int are linked:
    

    char c = 'A';
    int code = c;                // 65
    char next = (char) (c + 1);  // 'B'
    System.out.println('A' + 1); // 66 (the math gives an int)
    System.out.println((char) 66); // B

    Mixed arithmetic gets promoted automatically:

    byte, short and char become int in any calculation.
    If one operand is long, float or double, the whole expression becomes that bigger type.

    byte a = 10, b = 20;
    byte c = a + b;              // error: a + b is an int
    byte c = (byte) (a + b);     // fine

    System.out.println(10 / 3);        // 3
    System.out.println(10 / 3.0);      // 3.3333333333333335
    System.out.println((double) 10 / 3); // 3.3333333333333335 (cast first, then divide)
    System.out.println((double) (10 / 3)); // 3.0 (divides first, so too late)

    Special case: compound assignment casts for you:

    byte b = 10;

    b += 5;
    
*/
// import java.util.Scanner;
// public class JavaFile {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);        

        // System.out.println((byte) 200);
        // System.out.println('A'+1);
        // System.out.println((char) ('A'+1));
        // System.out.println(5/2+5/2.0);
        // System.out.println((int) 7.9+ (int) 2.9);
        // System.out.println(Integer.MAX_VALUE+1);

        // Print the minimum and maximum of byte, short, int and long using the constants (Byte.MIN_VALUE, Byte.MAX_VALUE and so on)

        // System.out.println(Byte.MIN_VALUE);
        // System.out.println(Byte.MAX_VALUE);
        // System.out.println(Short.MIN_VALUE);
        // System.out.println(Short.MAX_VALUE);
        // System.out.println(Integer.MIN_VALUE);
        // System.out.println(Integer.MAX_VALUE);
        // System.out.println(Long.MIN_VALUE);
        // System.out.println(Long.MAX_VALUE);

        // double Celsius = 100;

        // double Fahrenheit = Celsius * (9.0/5) + 32;

        // System.out.println(Fahrenheit);

        // char Letter = 'S';
        // int code = Letter;
        // System.out.println(code);
        // int code1 = 97;
        // char ch = (char) code1;
        // System.out.println(ch);


        // System.out.println(-7 / 2);
        // System.out.println(-7 % 2);
        // System.out.println(5.5 % 2);
        // System.out.println(10 / 3 * 3);
        // System.out.println(~0);
        // System.out.println(-8 >> 1);
        // System.out.println(6 ^ 3);
        // System.out.println(1 << 4);


        //  1. Check whether a number is odd or even using only &.
        // int num = 5; 
        // if ((num & 1) == 0){
        //     System.out.println("even");
        // }
        // else{
        //     System.out.println("odd");
        // }

        // // 2. Check whether a number is a power of two.
        
        // if (num > 0 && (num & (num - 1)) == 0){
        //     System.out.println("it is a power of 2");
        // }
        // else{
        //     System.out.println("it is not a power of 2");
        // }

        // // 3. Read a number and print the last digit, the tens digit and the number without its last digit, using % and /

        // long digit = sc.nextLong();

        // long lastDigit = digit % 10;
        // long tensDigit = (digit / 10) % 10;
        // long numberWithoutLastDigit = digit / 10;

        // System.out.println(lastDigit);
        // System.out.println(tensDigit);
        // System.out.println(numberWithoutLastDigit);

        // // 4. Count the 1 bits in a number, using a loop with n & 1 and n >> 1, not Integer.bitCount. Compare your result against Integer.bitCount to check it
        // int n = 13;
        // int orginal = n;
        // int count = 0;
        // while (n >0){
        //     if((n&1)!=0){
        //         count++;
        //     }
        //     n >>= 1;
        // }
        
        // System.out.println(count+"  "+Integer.bitCount(orginal));


        // int[] nums = {7,3,5,3,5};
        // int result = 0;
        // for (int n2: nums) {
        //     result ^= n2;
        // }
        // System.out.println(result);   // 7
    // }

// }


// 1. Relational operators

// They compare two values and give a boolean.

// Operator	Meaning	Example	Result
// ==	Equal to	5 == 5	true
// !=	Not equal to	5 != 3	true
// > <	Greater, less	5 > 3	true
// >= <=	Greater or equal, less or equal	5 <= 5	true
// java
// boolean adult = age >= 18;
// System.out.println('a' < 'b');   // true (compares character codes)
// 2. Comparison traps

// Strings: use .equals(), not ==.

// java
// String a = new String("hi");
// String b = "hi";
// System.out.println(a == b);        // false (different objects)
// System.out.println(a.equals(b));   // true  (same text)

// Two string literals like "hi" == "hi" can give true because Java reuses them. That's an accident of how Java stores literals, so never rely on it.

// Decimals: don't use ==.

// java
// System.out.println(0.1 + 0.2 == 0.3);   // false
// System.out.println(Math.abs((0.1 + 0.2) - 0.3) < 1e-9);   // true: check "close enough"

// = vs ==:

// java
// if (x = 5) { }          // compile error for int, good
// boolean flag = false;
// if (flag = true) { }    // compiles! assigns true, then the condition is always true

// Assignment = stores a value. Comparison == asks a question.

// Relational operators don't chain. Python allows 1 < x < 10, but Java doesn't:

// java
// if (1 < x < 10) { }          // compile error
// if (x > 1 && x < 10) { }     // correct
// 3. Logical operators
// Operator	Meaning	Python equivalent
// &&	AND: both must be true	and
// ||	OR: at least one is true	or
// !	NOT: flips true and false	not

// Short-circuit: Java stops evaluating as soon as the answer is known.

// java
// int x = 0;
// if (x != 0 && 10 / x > 1) { }    // safe: left side is false, so right side never runs
// if (x == 0 || 10 / x > 1) { }    // safe: left side is true, so right side never runs

// This is why you can write a null check and a use of the object in the same condition:

// java
// if (name != null && name.length() > 3) { }

// Precedence: ! first, then &&, then ||. So a || b && c means a || (b && c). Add parentheses to make your intent obvious.

// 4. if, else if, else
// java
// if (marks >= 90) {
//     System.out.println("A");
// } else if (marks >= 75) {
//     System.out.println("B");
// } else {
//     System.out.println("C or below");
// }
// The condition must be a boolean. Unlike Python, if (1) or if (name) doesn't compile.
// Java checks conditions top to bottom and runs only the first match.
// Always use braces, even for one line. These are the usual bugs without them:
// java
// if (x > 5)
//     System.out.println("big");
//     System.out.println("done");      // always runs: not part of the if

// if (x > 5);                           // stray semicolon: the if body is empty
// {
//     System.out.println("big");        // always runs
// }

// Nested if and the dangling else: an else belongs to the nearest if.

// java
// int a = 5;
// if (a > 3)
//     if (a > 10)
//         System.out.println("A");
//     else
//         System.out.println("B");      // belongs to the inner if → prints B

// Braces remove all doubt.

// Combining conditions beats deep nesting:

// java
// if (age >= 18 && hasId) { }          // instead of an if inside an if
// 5. switch
// java
// int day = 3;
// switch (day) {
//     case 1:
//         System.out.println("Mon");
//         break;
//     case 2:
//         System.out.println("Tue");
//         break;
//     case 3:
//         System.out.println("Wed");
//         break;
//     default:
//         System.out.println("Other");
// }

// Fall-through: without break, execution continues into the next case.

// java
// switch (day) {
//     case 6:
//     case 7:
//         System.out.println("Weekend");   // runs for 6 and for 7
//         break;
//     default:
//         System.out.println("Weekday");
// }

// Sometimes it's useful (as above), but often it's a bug.

// Modern form (Java 14+): the arrow style has no fall-through and no break, and it can return a value.

// java
// String type = switch (day) {
//     case 6, 7 -> "Weekend";
//     case 1, 2, 3, 4, 5 -> "Weekday";
//     default -> "Invalid";
// };

// If a branch needs several lines, use a block and yield:

// java
// int score = switch (grade) {
//     case 'A' -> 90;
//     case 'B' -> {
//         System.out.println("Good");
//         yield 75;
//     }
//     default -> 0;
// };

// What can you switch on? int, char, byte, short, String and enum. Not long, float, double or boolean.

// java
// switch (command) {                    // String works
//     case "start" -> System.out.println("Starting");
//     case "stop"  -> System.out.println("Stopping");
//     default      -> System.out.println("Unknown");
// }

// Rules: case values must be constants and can't repeat. A switch expression that returns a value must cover every possibility, so it needs a default.

// if or switch? Use if for ranges and conditions (marks >= 75). Use switch for a fixed set of exact values (menu choices, days, commands).

// Your turn

// A. Predict on paper first, then run:

// java
// // 1
// int a = 5;
// if (a > 3)
//     if (a > 10)
//         System.out.println("A");
//     else
//         System.out.println("B");

// // 2
// System.out.println(5 > 3 == true);

// // 3
// int x = 0;
// if (x != 0 && 10 / x > 1) System.out.println("yes");
// else System.out.println("no");

// // 4
// String p = new String("hi");
// String q = "hi";
// System.out.println(p == q);
// System.out.println(p.equals(q));

// // 5
// int d = 2;
// switch (d) {
//     case 1: System.out.print("one ");
//     case 2: System.out.print("two ");
//     case 3: System.out.print("three "); break;
//     default: System.out.print("other ");
// }

import java.util.Scanner;

public class JavaFile {

    public static void main(String[] args){
        // int year = 2023;
        // if (year%4==0 && year%100!=0 || year%400==0){
        //     System.out.println("yes");
        // }
        // else{
        //     System.out.println("no");
        // }

        // // Largest of 3 
        // int a=10;
        // int b=20;
        // int c=30;
        // if (a>b && a>c){
        //     System.out.println("a");
        // }
        // else if (b>a && b>c){
        //     System.out.println("b");
        // }
        // else {
        //     System.out.println("c");
        // }

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter value 1: ");
        int val1 = sc.nextInt();
        System.out.println("Enter value 2: ");
        int val2 = sc.nextInt();
        System.out.println(" 1. add 2.Sub 3. Mul 4.Div ");
        System.out.println("Enter option :  ");
        int val3 = sc.nextInt();

        switch (val3) {
            case 1:
                System.out.println("Addition :"+(val1+val2));
                break;
            case 2:
                System.out.println("Subtraction :"+(val1 - val2));
                
                break;
            case 3:
                System.out.println("multiplication:"+(val1*val2));
                
                break;
            case 4:
                if (val1!=0 && val2!=0){
                    
                    System.out.println("Addition :"+val1+val2);
                }
                else{
                    System.out.println("Zero Value error");
                }
                
                break;
        
            default:

                break;
        }
        
    }
}