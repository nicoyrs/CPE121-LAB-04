import java.util.Scanner;    
    import java.util.Arrays;    
         
    public class ArrayBasics {    
        public static void main(String[] args) {    
            Scanner scanner = new Scanner(System.in);    
         
            System.out.println("=== Array Basics Demo ===\n");    
         
              
            System.out.println("--- Method 1: Direct Initialization ---");    
            int[] numbers = {10, 20, 30, 40, 50};    
            System.out.println("Array: " + Arrays.toString(numbers));    
            System.out.println("Length: " + numbers.length);    
            System.out.println("First element: " + numbers[0]);    
            System.out.println("Last element: " + numbers[numbers.length - 1]);    
         
               
            System.out.println("\n--- Method 2: Create and Populate ---");    
            System.out.print("Enter array size: ");    
            int size = scanner.nextInt();    
         
            int[] userArray = new int[size];    
            System.out.println("Enter " + size + " integers:");    
         
            for (int i = 0; i < userArray.length; i++) {    
                System.out.print("Element [" + i + "]: ");    
                userArray[i] = scanner.nextInt();    
            }    
         
            
            System.out.println("\n--- Traversal: Traditional For Loop ---");    
            System.out.print("Array elements: ");    
            for (int i = 0; i < userArray.length; i++) {    
                System.out.print(userArray[i] + " ");    
            }    
            System.out.println();    
         
               
            System.out.println("\n--- Traversal: Enhanced For Loop ---");    
            System.out.print("Array elements: ");    
            for (int element : userArray) {    
                System.out.print(element + " ");    
