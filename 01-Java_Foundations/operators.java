public class operators{
    public static void main (String[] args){
        //int n;
// Arithmetic 
        // System.out.println(10 + 1);     //11
        // System.out.println(10 - 1);     //9
        // System.out.println(10 * 1);     //10
        // System.out.println(12 / 2);     //6
        // System.out.println(12 % 2);     //0
        // n % 2 == 0      //Checking for even 
        // n % 2 != 0      //Checking for not even
        // n % 10       //Gives the number's last digit
        // n / 10       // Gives the number without last digit
        // n % 3 == 0       // Checking if n is divisible by 3
        // int x = 123;
        // System.out.println(x % 10); // 3 is the output
        // int x = 5;
        // x--;
        // System.out.println(x);
        // int a = 5;
        // int b = a++;        // First uses/stores a and then increments 
        // System.out.println(b);
        // System.out.println(a);
        // int a = 5;
        // int b = ++a;
        // System.out.println(b);
        // System.out.println(a);
// Relational operators: compare two values, ALWAYS give true or false
        // ==   equal to              (x == 7)
        // !=   not equal to          (x != 7)
        // <    less than             (x < 10)
        // >    greater than          (x > 10)
        // <=   less than or equal    (x <= 7)
        // >=   greater than or equal (x >= 8)
        //System.out.println(10 > 1);
        // = stores a value (assignment). == asks "are these equal?" (comparison)
        // if (x = 5) is a compile error, because an if needs true/false
        // 1 < x < 10 is NOT allowed in Java. Write x > 1 && x < 10
        // Don't use == on decimals: 0.1 + 0.2 == 0.3 is false
        // For Strings/objects, == checks same object. Use .equals() for content
// Logical operators: combine true/false conditions
        // &&  AND  -> true only if BOTH sides are true
        // ||  OR   -> true if AT LEAST ONE side is true
        // !   NOT  -> flips true to false and false to true
        // Short-circuit: A && B skips B if A is false; A || B skips B if A is true
        // Range check: n >= 1 && n <= 10
        // Safe divide: x != 0 && 10 / x > 2
//Bitwise operators: 
        // System.out.println(6 & 3);
        // System.out.println(6 | 3);
        // System.out.println(6 ^ 3);
        // System.out.println(6^3);
        // System.out.println(6 >> 2);
        // System.out.println(6 << 3);
    }
}
