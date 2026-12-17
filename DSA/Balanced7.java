import java.util.*;
public class Balanced7 {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);  
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println(isBalanced(arr));
    }
    public static int isBalanced(int[] arr){
        int leftsum=0;
        int total=0;
        for(int i=0;i<arr.length;i++){
            total+=arr[i];
        }
        for(int i=0;i<arr.length;i++){
            if(leftsum==total-leftsum-arr[i]){
                return i;
            }
            leftsum+=arr[i];
        }
        return -1;
    }
}
