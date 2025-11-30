import java.util.Scanner;
  public class Activity4{
   public static void main(String [] args){

   Scanner sc = new Scanner(System.in);
   System.out.println("Enter the minutes passed since midnight");
   int num = sc.nextInt();
  
   int hours = (num/60) % 24;
   int minutes = num % 60;
 
   System.out.println("The time is :" + hours  +   minutes);

 }
}