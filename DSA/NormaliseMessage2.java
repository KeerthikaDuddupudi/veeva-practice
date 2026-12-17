import java.util.*;
public class NormaliseMessage2 {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        System.out.println(Message(s));

    }
    public static String Message(String s){
        StringBuilder sb=new StringBuilder();
        for(char ch:s.toCharArray()){
            if(ch==' '){
                if(sb.length()>0 && sb.charAt(sb.length()-1)!=' '){
                    sb.append(" ");

                }
            }else{
                if(Character.isLetter(ch)){
                    sb.append(Character.toLowerCase(ch));
                }else{
                    sb.append(ch);
                }
               
            }
        }
        return sb.toString();
    }
}
