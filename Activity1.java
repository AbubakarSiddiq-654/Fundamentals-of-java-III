import java.util.Scanner;
  public class Activity1{
    public static void main(String [] args){

    Scanner sc = new Scanner (System.in);
    System.out.println("Enter the number in decimal:");
    
    double num = sc.nextDouble();
    int cents = (int)(num * 100);
    System.out.println("The cents are :"+ cents);



//Divide cents by 100 to find dollar again and cents

  int dollars = cents/100;
  System.out.println("Dollars :" + dollars);

  //the remaining cents are
  
   int remainingCentsD =  cents % 100;
   System.out.println("The remaining  cents after dollars are " + remainingCentsD); 

//Obtaning quarters
  
   int quarters =( remainingCentsD /25);
   System.out.println("Quarters equal to :" + quarters);
  
//remaining cents 
  
    int remainingCentsQ = remainingCentsD % 25;
    System.out.println("The remaining cents after quarters are equal to:"+ remainingCentsQ);  
    
//Finding dimes

    int dimes = remainingCentsQ /10;
    System.out.println("Dimes equal to:" + dimes);
//remaining cents
    int remainingCentsDi = remainingCentsQ %10;
    System.out.println("The remaining cents after dimes are :" + remainingCentsDi);
 
//Finding Nickles

    int nickles = remainingCentsDi /5;
    System.out.println("Nickles equals to :" + nickles);

//remaining cents 
  
    int remainingCentsN = remainingCentsDi % 5;
    System.out.println("remaining cents after nickles are  called pennies:" + remainingCentsN);
    System.out.print("Pennies :");



}
}