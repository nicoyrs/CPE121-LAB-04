import java.util.Scanner;    
    import java.util.Arrays;    
         
    public class ArrayOperations {    
        public static void main(String[] args) {    
            Scanner scanner = new Scanner(System.in);    
         
            System.out.println("=== Array Operations Demo ===\n");    
         
                
            System.out.print("Enter number of elements: ");    
            int n = scanner.nextInt();    
            int[] arr = new int[n];    
         
            System.out.println("Enter " + n + " integers:");    
            for (int i = 0; i < n; i++) {    
                System.out.print("Element [" + i + "]: ");    
                arr[i] = scanner.nextInt();    
            }    
         
            System.out.println("\nOriginal array: " + Arrays.toString(arr));    
         
               
            System.out.println("\n--- Sum and Average ---");    
            int sum = 0;    
            for (int num : arr) {    
                sum += num;    
            }    
            double average = (double) sum / arr.length;    
            System.out.println("Sum: " + sum);    
            System.out.printf("Average: %.2f%n", average);    
         
            
            System.out.println("\n--- Minimum and Maximum ---");    
            int min = arr[0];    
            int max = arr[0];    
            int minIndex = 0;    
            int maxIndex = 0;    
         
            for (int i = 1; i < arr.length; i++) {    
                if (arr[i] < min) {    
                    min = arr[i];    
                    minIndex = i;    
                }    
                if (arr[i] > max) {    
                    max = arr[i];    
                    maxIndex = i;    
                }    
            }    
            System.out.println("Minimum: " + min + " at index " + minIndex);    
            System.out.println("Maximum: " + max + " at index " + maxIndex);    
         
            // Operation 3: Linear Search    
            System.out.println("\n--- Linear Search ---");    
            System.out.print("Enter value to search: ");    
            int searchValue = scanner.nextInt();    
         
            int foundIndex = -1;    
            for (int i = 0; i < arr.length; i++) {    
                if (arr[i] == searchValue) {    
                    foundIndex = i;    
                    break;    
                }    
            }    
         
            if (foundIndex != -1) {    
                System.out.println(searchValue + " found at index " + foundIndex);    
            } else {    
                System.out.println(searchValue + " not found in array");    
            }    
         
              
            System.out.println("\n--- Count Occurrences ---");    
            System.out.print("Enter value to count: ");    
            int countValue = scanner.nextInt();    
         
            int count = 0;    
            for (int num : arr) {    
                if (num == countValue) {    
                    count++;    
                }    
            }    
            System.out.println(countValue + " appears " + count + " time(s)");    
         
              
            System.out.println("\n--- Reverse Array ---");    
            int[] reversed = new int[arr.length];    
            for (int i = 0; i < arr.length; i++) {    
                reversed[i] = arr[arr.length - 1 - i];    
            }    
            System.out.println("Reversed: " + Arrays.toString(reversed));    
         
               
            System.out.println("\n--- Copy and Sort ---");    
            int[] sorted = Arrays.copyOf(arr, arr.length);    
            Arrays.sort(sorted);    
            System.out.println("Original: " + Arrays.toString(arr));    
            System.out.println("Sorted:   " + Arrays.toString(sorted));    
         
             
            System.out.println("\n--- Even and Odd Numbers ---");    
            System.out.print("Even numbers: ");    
            for (int num : arr) {    
                if (num % 2 == 0) {    
                    System.out.print(num + " ");    
                }    
            }    
            System.out.println();    
