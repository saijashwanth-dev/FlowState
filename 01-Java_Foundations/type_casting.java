public class type_casting {
    public static void main(String[] args){
    //int a = 100;
    //long b = a;     //implicit conversion/ casting
    // double a1 = 10.9999;    // Small to Big 
    // int a2 = (int) a1;  //Explicit conversion/casitng Data lost
    // System.out.println(a2); // Big to Small
    // char a3 = 'A';
    // int a4 = a3; //A char widens to its number code(ACSII)
    // System.out.println(a4);
    // ===== 1. IMPLICIT (WIDENING): small -> big, automatic, no data lost =====
        // Order: byte -> short -> int -> long -> float -> double
        int a = 100;
        long b = a;                       // int -> long, no cast needed
        double c = a;                     // int -> double, becomes 100.0
        System.out.println(b);            // 100
        System.out.println(c);            // 100.0

        // ===== 2. EXPLICIT (NARROWING): big -> small, needs (type), data can be lost =====
        double a1 = 10.9999;
        // int a2 = a1;                   // ERROR: possible lossy conversion from double to int
        int a2 = (int) a1;                // cast TRUNCATES (chops decimals), does NOT round
        System.out.println(a2);           // 10

        // ===== 3. char <-> int =====
        char a3 = 'A';
        int a4 = a3;                      // char widens to its ASCII/Unicode code
        System.out.println(a4);           // 65
        char a5 = (char) 66;              // int -> char is narrowing, needs a cast
        System.out.println(a5);           // B

        // ===== 4. Integer division trap =====
        System.out.println(10 / 4);       // 2    (int / int = int, decimals dropped)
        System.out.println(10 / 4.0);     // 2.5  (one side is double, so result is double)
        System.out.println((double) 10 / 4); // 2.5 (cast applies to 10 first, then divide)

        // ===== 5. Widening also happens in method calls =====
        System.out.println(square(4));    // 16.0 (int 4 widens to 4.0)
    }
}
