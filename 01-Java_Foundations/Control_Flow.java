public class Control_Flow {
    public static void main(String[] args){
// Control flow: 
    // if / else if / else
        // Only the FIRST block whose condition is true runs; the rest are skipped
        // Condition must be boolean (use ==, not =)
        // Put the strictest condition first
        // Always use { } braces
        // Nested if: an if inside an if; often the same as using &&
    // switch: compare ONE value against many fixed options
        // Works on int, char, String, enum (not double or boolean)
        // Case values must be constants, no ranges (use if/else for ranges)
        // break stops execution; WITHOUT break it falls through to the next case
        // default runs when nothing matches (like else)
        // Grouping: case 6: case 7: runs the same code
        // Switch expression: String s = switch (x) { case 1 -> "A"; default -> "B"; };
        // -> style has no fall-through and returns a value
        int a =2;
        switch(a){
            case 1 :

        }
    // Loops: repeat code while a condition holds
        // for: use when you know how many times. for (init; condition; update)
        //   init runs once, condition is checked before every iteration, update runs after
        // while: entry-controlled, checks first, can run 0 times
        // do-while: exit-controlled, runs the body first, always at least once (note the ; at the end)
        // break: exits the innermost loop only
        // continue: skips the rest of this iteration and goes to the next one
        //   (in a for loop the update still runs)
    //FizzBuzz:
        int s = 30;
        for(int i=1;i<=s;i++){
            if (i % 3 == 0 && i % 5 == 0){
                System.out.println("FizzBuzz");
            }else if(i % 5 == 0){
                System.out.println("Buzz");
            }else if(i%3 == 0 ){
                System.out.println("Fizz");
            }else{
                System.out.println(i);
            }
        }
    }
}
