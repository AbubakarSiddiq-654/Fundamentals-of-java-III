import java.util.Scanner;
public class Activity5{
   public static void main(String [] args){
   Scanner sc = new Scanner(System.in);
   
   System.out.println("Enter the amount of milk in liters :");
   double amountMilk = sc.nextDouble();
  int milkCartons =(int)Math.ceil(amountMilk/3.78);
   System.out.println("The number of carton of milk is =" + milkCartons);
  
   double costOfMilk = milkCartons * 0.38;
   System.out.println("The total cost of milk is:" + costOfMilk);

   double profitPerCarton =milkCartons * 0.27;
   System.out.println("The profit is :" + profitPerCarton);

}
}
    
