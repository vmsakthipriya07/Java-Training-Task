import java.util.Scanner;
public class Cart{
   public static void main(String[]args){
      int size;
      int cart;
      Scanner sc=new Scanner(System.in);
      System.out.println("enter no.of elements : ");
      size=sc.nextInt();
      sc.nextLine();
      String [] arr=new String[size];
       for(int i=0;i<arr.length;i++){
         System.out.println("enter a element : ");
         arr[i]=sc.nextLine();
       }
         System.out.println("enter the index of a element to remove : ");
         int index =sc.nextInt();
         if(index>=0 && index<size){
            System.out.println("removed :"+arr[index]);
         }
         else{
            System.out.println("invalid element");
         }

         
      }
   }
