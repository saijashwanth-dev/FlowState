public class Strings {
        public static void main(String[] args){
            String s = "Hello";
            s = s.concat("World");
            String t = s.substring(1,4);    
            System.out.println(s);  //HelloWorld
            System.out.println(t);  //ell
            System.out.println(s.charAt(t.length()-1)); //l
            System.out.println(s.indexOf("l")); //2
            
            StringBuilder sb = new StringBuilder("Hello");
            sb.append("World");
            // sb.reverse();
            System.out.println(sb);
/*
        * STRINGS AND STRINGBUILDER (Module 1.1)
        *
        * 1. STRING IS IMMUTABLE
        *    - A String object can never be changed after it is created.
        *    - Methods like concat(), toUpperCase(), substring() return a NEW String.
        *    - If you don't store the returned value, it is lost:
        *        s.concat("World");        // result discarded, s is still "Hello"
        *        s = s.concat("World");    // s now points to "HelloWorld"
        *    - Box and label: the variable s is a label. Reassigning moves the label
        *      to a new box (object). It does not edit the old box.
        *    - "String s = ..." declares a variable. "s = ..." only reassigns it.
        *
        * 2. ADDING TO A STRING
        *    - concat("World") and + both build a new String (no space is added).
        *    - s += "!" is shorthand for s = s + "!".
        *
        * 3. STRING METHODS
        *    - length()         number of characters (a method, so it has ())
        *    - charAt(i)        character at index i, counting from 0
        *    - substring(a, b)  index a up to but NOT including b
        *                       "Hello".substring(1, 4) gives "ell"
        *    - indexOf("x")     first position of x, or -1 if not found
        *                       "HelloWorld".indexOf("l") gives 2
        *    - equals()         compares contents; == compares whether it is the same object
        *
        * 4. STRINGBUILDER IS MUTABLE
        *    - One box, edited in place, so no reassigning is needed.
        *        sb.append("World");   sb.reverse();
        *    - Other methods: insert(i, x), deleteCharAt(i), toString()
        *    - Use it for building strings in loops. += creates a new String
        *      every time.
        *    - sb is a StringBuilder variable, not a String variable.
 */
        }
}

