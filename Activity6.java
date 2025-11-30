import java.util.Scanner;

public class Activity6{
  public static void main(String [] args){
   Scanner sc = new Scanner (System.in);
  
   double payRate = 15.50;
 
   System.out.println("Enter hours you worked in week 1 :");
   double hoursweek1 = sc.nextDouble();
   double week1income =( payRate * hoursweek1);
   System.out.println("Your income in 1st week:" + week1income);
    
    
   System.out.println("Enter hours you worked in week 2 :");
   double hoursweek2 = sc.nextDouble();
   double week2income =(payRate * hoursweek2);
   System.out.println("Your income in 2nd week:" + week2income);

   System.out.println("Enter hours you worked in week 3 :");
   double hoursweek3 = sc.nextDouble();
   double week3income = (payRate * hoursweek3);
   System.out.println("Your income in 3rd week:" + week3income);
   
   System.out.println("Enter hours you worked in week 4 :");
   double hoursweek4 = sc.nextDouble();
   double week4income = ( payRate * hoursweek4);
   System.out.println("Your income in 4th week:" + week4income);
 
   System.out.println("Enter hours you worked in week 5 :"); 
   double hoursweek5 = sc.nextDouble();
   double week5income = ( payRate * hoursweek5);
   System.out.println("Your income in 5th week:" +week5income );
    
   double totalIncome = week1income +week2income + week3income + week4income + week5income;
   System.out.println("your total income :" + totalIncome);

// Salary after tax
   
   double netIncome = totalIncome - (totalIncome * 0.14);
   System.out.println("your salary after 14 percent tax is :" + netIncome);

//After 10 percent (Byuing clothes and other things)
     
   double moneyspent1 =  (netIncome * 0.1);
   System.out.println(" money spent on buying clothes and other things:" + moneyspent1);


//1 percent money spent on buying school stuffs
   
    double moneyspent2 = netIncome * 0.01;
    System.out.println("Money spent on buyingschool stuff  :" + moneyspent2);

//25 percent on buying bonds
    double remainingMoney = netIncome - (moneyspent1 + moneyspent2);
   double moneyspent3 = remainingMoney *0.25;
   System.out.println("Money spent buying bonds :"  + moneyspent3);
 
// Parents Buying for you
    
   double parentsBuying = moneyspent3 * 0.50;


System.out.println("The money your parents spent for buying bonds for you is :" + parentsBuying);

   
   

}
}

