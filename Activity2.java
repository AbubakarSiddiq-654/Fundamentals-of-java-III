public class Activity2{
   public static void main(String [] args){
    double regularWage;
    double regularHours=40;
    double basePay =25;
    regularWage = basePay * regularHours;
   // System.out.println("The Salary is :" +regularWage);
    double overTime = 10;
    double overTimePay = 37.5;
    double overTimeWage = overTime * overTimePay;
   // System.out.println("And overtime Salary is :" + overTimeWage);
    double totalSalary = regularWage + overTimeWage;
    System.out.println("The total salary is :" + totalSalary);
}
}