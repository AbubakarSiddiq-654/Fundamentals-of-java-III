import java.util.Scanner;


public class Activity7{
  public static void main (String [] args){
   Scanner sc = new Scanner(System.in);
 
   System.out.println("How many tickets are sold for class A:");
   int classAtickets = sc.nextInt();
   int resultA = classAtickets * 20;
   
   System.out.println("How many tickets are sold for class B:");
   int classBtickets = sc.nextInt();
   int resultB = classBtickets * 15;
   
   System.out.println("How many tickets are sold for ckass C:");
   int classCtickets = sc.nextInt();
   int resultC = classCtickets * 10;
  
    System.out.println("How many tickets are sold for ckass D:");
   int classDtickets = sc.nextInt();
   int resultD = classDtickets * 5;
   
   int totalResult = resultA + resultB + resultC + resultD;
   System.out.println("Total income is :" + totalResult);
  }
}