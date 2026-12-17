import java.util.*;
public class productCodes5 {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine(); 
        String p=sc.nextLine();
        StringBuilder sb1=new StringBuilder();
        StringBuilder sb2=new StringBuilder();
        String s1=ProductCode(s, sb1);
        String s2=ProductCode(p, sb2);
        System.out.println(s1.equals(s2));
    }
    public static String ProductCode(String s,StringBuilder sb1){
      
        for(char ch:s.toCharArray()){
           if(!Character.isLetterOrDigit(ch)){
               continue;
           }else{
            if(Character.isLetter(ch)){
                sb1.append(Character.toLowerCase(ch));
            }else{
                sb1.append(ch);
            }
           }
        }
        return sb1.toString();
    }
}
