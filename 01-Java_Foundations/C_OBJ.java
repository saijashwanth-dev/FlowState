class calculator{
    public int add(int a,int b){
        int res= a+b;
        return res;
    }
}
public class C_OBJ {
    public static void main(String[] args){
        int a=10;
        int b=12;
        calculator add=new calculator();
        int result =add.add(a,b);
        System.out.println(result);
    }

}