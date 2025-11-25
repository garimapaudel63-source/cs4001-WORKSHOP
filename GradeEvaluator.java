import java.util.Scanner;


public class GradeEvaluator
{
   public static void main(String []args){
       Scanner scan= new Scanner (System.in);
       int grade;
       System.out.println("please enter your grade:");
       grade=scan.nextInt();
       if(grade>=40){
           System.out.println("pass:");
       }
       
       else{
           System.out.println("fail:");
       }
       
    }
}