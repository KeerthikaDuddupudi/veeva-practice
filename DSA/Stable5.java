 import java.util.Scanner;
public class Stable5 {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);  

        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println(isStable(arr));
    }
    public static int isStable(int[] arr){
        int count=1;
        int max=1;
        for(int i=0;i<arr.length-1;i++){
            if(arr[i]<=arr[i+1]){
                count++;
            }else{  
                count=1;
            }
            max=Math.max(max,count);
        }
        return max;
    }
}
