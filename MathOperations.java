

public class MathOperations
{
    public static void main(String []args){
        int num1=25;
        int num2=7;
          boolean bool1 = true;

        //  Arithmetic Operators
        System.out.println("--- 1. Arithmetic ---");
        System.out.println("num1 + num2 = " + (num1 + num2)); // Addition
        System.out.println("num1 % num2 = " + (num1 % num2)); // Modulus (Remainder)
        
        //  Unary Operators
        System.out.println("\n--- 2. Unary ---");
        int count = 5;
        System.out.println("Pre-increment: " + (++count)); 
        System.out.println("Logical NOT: " + (!bool1)); 

        //  Assignment Operators
        System.out.println("\n--- 3. Assignment ---");
        int result = 50; 
        result += 10; // Compound Assignment
        System.out.println("result after += 10: " + result); 

        //  Relational (Comparison) Operators
        System.out.println("\n--- 4. Relational ---");
        System.out.println("num1 > num2: " + (num1 > num2));
        
        //  Logical Operators
        System.out.println("\n--- 5. Logical ---");
        System.out.println("AND (true && false): " + (bool1 && false)); 
        System.out.println("OR (true || false): " + (bool1 || false));
        
        //  Conditional (Ternary) Operator
        System.out.println("\n--- 6. Ternary ---");
        String comparison = (num1 % 2 == 0) ? "Even" : "Odd";
        System.out.println("Is num1 Even or Odd? " + comparison);
        
        
}
 }
    
    