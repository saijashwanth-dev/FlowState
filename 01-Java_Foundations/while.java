class While{
    public static void main(String[] args){

        int i = 1;
        
        while (i<=5){   //debugging use chesi loop flow chudu--!
            System.out.println("HELLO " + i);
            i++;        //loop lo malli loop use chesthe nested loop antaru--!
            int x = 1;
            while(x<5){
                System.out.println("NAMASTE " + x);
                x++;
            }
        }
        System.out.println(i);
        int b = 5;
        do{
            System.out.println("HELLO " + b);
        }while(b<=4);
    }
        
}