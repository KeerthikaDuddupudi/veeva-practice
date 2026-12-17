import java.util.*;
public class Rearrangement3 {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int nums[]=WaveArray(arr,n);
        for(int i=0;i<n;i++){
            System.out.print(nums[i]+" ");
        }
    }

        public static int[] WaveArray(int arr[],int n){
            Arrays.sort(arr);
            int idx=0;
            if(n%2!=0){
                idx=1;
            }
            for(int i=0;i<n-idx;i+=2){
                swap(arr,i,i+1);
            }
         return arr;
        }
        public static void swap(int arr[],int i,int j){
            int temp=arr[i];
            arr[i]=arr[j];
            arr[j]=temp;
        }
    
}
