
public class datatypeinspector
{
    public static void main(String []args){
         System.out.println("--- Java Primitive Data Type Inspector ---\n");
        
        // 1. Integer Types (Whole Numbers)
        
        // byte: 8-bit, range: -128 to 127
        byte byteValue = 127; 
        System.out.println("1. byte:\t\t" + byteValue + " (Smallest integer type)");
        
        // short: 16-bit, range: -32,768 to 32,767
        short shortValue = 30000;
        System.out.println("2. short:\t\t" + shortValue);
        
        // int: 32-bit, default for whole numbers
        int intValue = 2000000;
        System.out.println("3. int:\t\t\t" + intValue + " (Standard integer type)");
        
        // long: 64-bit, requires 'L' suffix for large literals
        long longValue = 9000000000L; 
        System.out.println("4. long:\t\t" + longValue + " (Used for very large numbers)");
        
        // 2. Floating-Point Types (Decimal Numbers)
        
        // float: 32-bit, requires 'f' or 'F' suffix
        float floatValue = 19.99f; 
        System.out.println("5. float:\t\t" + floatValue + " (Single precision decimal)");
        
        // double: 64-bit, default for decimal numbers
        double doubleValue = 123.456789;
        System.out.println("6. double:\t\t" + doubleValue + " (Double precision, default decimal type)");

        // 3. Character Type
        
        // char: 16-bit Unicode character, uses single quotes
        char charValue = 'A';
        System.out.println("7. char:\t\t" + charValue + " (Single character)");
        
        // 4. Boolean Type
        
        // boolean: stores only true or false
        boolean booleanValue = true;
        System.out.println("8. boolean:\t\t" + booleanValue + " (Used for logical conditions)");
        
        System.out.println("\n-------------------------------------------");
    }
    }
}