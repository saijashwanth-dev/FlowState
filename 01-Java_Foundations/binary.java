import java.util.*;
public class binary{
    public static int Searching(int key,int arr[],int low,int high){
            while(low <= high){
                int mid = (low+high)/2;
                if(arr[mid]==key){
                    return mid;
                }else if(key < mid){
                    high = mid-1;
                }else{
                    low = mid+1;
                }
            }
            return -1;
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr = new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int key = sc.nextInt();
        int low =0;
        int high =arr.length-1;
        int result=Searching(key,arr,low,high);
        System.out.print(result);
    }
}