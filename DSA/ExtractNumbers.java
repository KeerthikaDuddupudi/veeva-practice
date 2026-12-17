
import java.util.Scanner;


public class ExtractNumbers {
  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    String s=scanner.nextLine();
    System.out.println(SumNumbers(s));
    
  }  
  public static int SumNumbers(String s){
    StringBuilder sb=new StringBuilder();
    int sum=0;
    for(char ch:s.toCharArray()){
       
        if(Character.isDigit(ch)){
            sb.append(ch);
        }else{
            if(sb.length()>0){
                sum+=Integer.parseInt(sb.toString());
                 sb.setLength(0); 
            }
        }
        
        

    }
    if(sb.length()>0){
                sum+=Integer.parseInt(sb.toString());
                 sb.setLength(0); 
            }

    return sum;
  }
}
