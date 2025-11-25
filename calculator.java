import java.util.Scanner;

/**
 * Write a description of class calculator here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class calculator
{
    public static void main(String []args){ 
        Scanner sc = new Scanner(System.in);
        int phone;
        int age;
        System.out.println("Please enter your phone number:");
        phone = sc.nextInt();
        System.out.println("Please enter your age:");
        age= sc.nextInt();
        
        System.out.println("The entered phone number and age is:" +phone );
        System.out.println("The entered age is:" +age );
    }
}
    
    
