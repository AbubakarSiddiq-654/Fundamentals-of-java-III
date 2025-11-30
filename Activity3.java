import java.util.Scanner;
public class Activity3{
  public static void main(String [] args){
    Scanner sc = new Scanner (System.in);
    System.out.println("Enter first number:");
    int first =sc.nextInt(); 
    
     System.out.println("Enter second number:");
     int second =sc.nextInt(); 
 
     System.out.println("Enter third number:");
     int third =sc.nextInt(); 
	int number1;

    if(first % 2 ==0){
        number1 = first/2;
        System.out.println(number1);
   
    } else{  
       number1 = (first + 1) / 2; 
       System.out.println(number1);
 }
	int number2;

      if( second % 2 == 0){
        number2 = second/2;
        System.out.println(number2);
    
    }else{
       number2 = (second +1)/2;
       System.out.println(number2);
 }
	int number3;

    if(third % 2 == 0){
       number3 = third/2;
       System.out.println(number3);
    }else{
       number3 =(third + 1)/2;
       System.out.println(number3);
 }

int total_sum = number1 + number2 +number3;

	System.out.println(total_sum);

  sc.close();
  
    
 }
}