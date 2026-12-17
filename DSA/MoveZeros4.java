
import java.util.Scanner;

public class MoveZeros4 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int nums[]=Move(arr,n);
        for(int i=0;i<n;i++){
            System.out.print(nums[i]+" ");
        }
    }
    public static int[] Move(int arr[],int n){
        int l=0;
        for(int r=0;r<n;r++){
            if(arr[r]!=0){
                swap(arr,l,r);
                l++;
            }
        }
        return arr;
         
    }
    public static void swap(int arr[],int i,int j){
            int temp=arr[i];
            arr[i]=arr[j];
            arr[j]=temp;
        }
}
