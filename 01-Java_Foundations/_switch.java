public class _switch{
    public static void main(String[] args){
        // switch(a){
        //     case 1:
        //         System.out.println("one");
                
        //     case 2:
        //         System.out.println("two");
        
        //     case 3:
        //         System.out.println("three");
                
        //     default:
        //         System.out.println("wrong input");
        int day = 1;
       
            String result = switch (day) {
                case 1 -> "monday";
                case 2 -> "tuesday";
                default-> "wrong input";
            };
            System.out.println(result);
        }
    }

