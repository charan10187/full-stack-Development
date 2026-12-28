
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
import java.util.Scanner;
public class JavaFile {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);        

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


        System.out.println(-7 / 2);
        System.out.println(-7 % 2);
        System.out.println(5.5 % 2);
        System.out.println(10 / 3 * 3);
        System.out.println(~0);
        System.out.println(-8 >> 1);
        System.out.println(6 ^ 3);
        System.out.println(1 << 4);


        //  1. Check whether a number is odd or even using only &.
        int num = 5; 
        if ((num & 1) == 0){
            System.out.println("even");
        }
        else{
            System.out.println("odd");
        }

        // 2. Check whether a number is a power of two.
        
        if (num > 0 && (num & (num - 1)) == 0){
            System.out.println("it is a power of 2");
        }
        else{
            System.out.println("it is not a power of 2");
        }

        // 3. Read a number and print the last digit, the tens digit and the number without its last digit, using % and /

        long digit = sc.nextLong();

        long lastDigit = digit % 10;
        long tensDigit = (digit / 10) % 10;
        long numberWithoutLastDigit = digit / 10;

        System.out.println(lastDigit);
        System.out.println(tensDigit);
        System.out.println(numberWithoutLastDigit);

        // 4. Count the 1 bits in a number, using a loop with n & 1 and n >> 1, not Integer.bitCount. Compare your result against Integer.bitCount to check it
        int n = 13;
        int orginal = n;
        int count = 0;
        while (n > 0){
            if((n&1)!=0){
                count++;
            }
        }

        System.out.println(count+"  "+Integer.bitCount(orginal));

        int[] nums = {7,3,5,3,5};
        int result = 0;
        for (int n2: nums) {
            result ^= n2;
        }
        System.out.println(result);   // 4


































































































































































































































































































































       
        





























































































































































































































    }
    
} 