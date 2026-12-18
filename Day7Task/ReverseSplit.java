import java.util.Scanner;
public class ReverseSplit{
    public static void main(String[]args){
         String str[];
         String revString="";
         Scanner sc=new Scanner(System.in);
         System.out.print("Enter a Sring : ");
         str=sc.nextLine().split(" ");
         for(int i=str.length-1;i>=0;i--){
            for(int j = str[i].length()-1; j >= 0; j--) {
               revString=revString+str[i].charAt(j);               
            }
            revString=revString+" ";
         }
         System.out.println(revString);
   }
}
