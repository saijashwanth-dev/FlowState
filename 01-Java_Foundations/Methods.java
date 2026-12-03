public class Methods {

    /*
     * METHODS: NOTES
     *
     * A method is a named block of code you can call again and again.
     * Syntax:  static returnType name(parameters) { body }
     *
     * - parameters = the inputs a method takes (the variables in the brackets)
     * - arguments  = the actual values you pass in when calling it
     * - return type = the type of value the method hands back
     * - void = the method returns nothing
     */

    // 1. void method: does something, returns nothing
    static void greet(String name) {
        System.out.println("Hi " + name);
    }

    // 2. returning method: the return type must match what you return,
    //    and "return" sends the value back to whoever called the method
    static int add(int a, int b) {
        return a + b;
    }

    // 3. a returned value is only useful if you catch or use it
    //    int r = add(3, 4);      -> stored in r
    //    add(3, 4);              -> returned value is thrown away

    // 4. OVERLOADING: same name, different parameter types (or count).
    //    The TYPE of the argument decides which version runs.
    static String kind(int a)    { return "whole"; }
    static String kind(double a) { return "decimal"; }
    //    kind(3) -> whole,  kind(3.14) -> decimal
    //    kind(10 / 4) -> 10 / 4 is integer division = 2 (an int) -> whole
    //    kind(10.0 / 4) -> 2.5 (a double) -> decimal

    // 5. PASS-BY-VALUE: Java passes a COPY of the value into the method.
    //    Changing the parameter inside does not change the original variable.
    static void change(int n) {
        n = 99;             // only the copy changes
    }

    // 6. To "change" a variable, return the new value and store it yourself
    static int bump(int n) {
        n = n + 10;
        return n;
    }

    public static void main(String[] args) {
        greet("Jashwanth");             // Hi Jashwanth

        int r = add(3, 4);
        System.out.println(r);          // 7

        System.out.println(kind(3));    // whole
        System.out.println(kind(3.14)); // decimal
        System.out.println(kind(10 / 4)); // whole

        int x = 5;
        change(x);
        System.out.println(x);          // 5, the original is untouched

        x = bump(x);
        System.out.println(x);          // 15, because we stored the returned value
    }
}