public class Strings {
        public static void main(String[] args){
            String s = "Hello";
            s = s.concat("World");
            String t = s.substring(1,4);    
            System.out.println(s);  //Hello World
            System.out.println(t);  //ell
            System.out.println(s.charAt(t.length()-1)); //l
            System.out.println(s.indexOf("l")); //2
        

        }
}

