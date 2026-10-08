// class calculator{
//     public int add(int a, int b){
//     return a + b;
//     }
// }
// class a_calculator extends calculator{
//     public int sub(int a, int b){
//     return a - b;
//     }
// }
// public class inheritance{
//     public static void main(String[] args){
        
//         a_calculator o2 = new a_calculator();
//         System.out.println(o2.add(1,9));
//         System.out.println(o2.sub(10,9));
//     }

// }
class animal{
    public String a(){
        return "ANIMAL";
    }
}
class dog extends animal{
    public String b(){
        return "BARK";
    }
}
class cat extends dog{
    public String c(){
        return "MEOW";
    }
}
public class inheritance{
    public static void main(String[] args){
        cat o1 = new cat();
        System.out.println(o1.a());
        System.out.println(o1.b());
        System.out.print(o1.c());
    }
}