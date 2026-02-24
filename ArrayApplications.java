import java.util.Scanner;    
    import java.util.Arrays;    
         
    public class ArrayApplications {    
        public static void main(String[] args) {    
            Scanner scanner = new Scanner(System.in);    
         
            System.out.println("=== Array Applications ===\n");    
         
                
            System.out.println("--- Student Grade Manager ---");    
            System.out.print("Enter number of students: ");    
            int numStudents = scanner.nextInt();    
            scanner.nextLine();    
         
            String[] names = new String[numStudents];    
            double[] grades = new double[numStudents];    
         
            for (int i = 0; i < numStudents; i++) {    
                System.out.print("Enter student " + (i + 1) + " name: ");    
                names[i] = scanner.nextLine();    
                System.out.print("Enter " + names[i] + "'s grade: ");    
                grades[i] = scanner.nextDouble();    
                scanner.nextLine();   
            }    
         
              
            double total = 0;    
            double highest = grades[0];    
            double lowest = grades[0];    
            String topStudent = names[0];    
            int passCount = 0;    
         
            for (int i = 0; i < numStudents; i++) {    
                total += grades[i];    
                if (grades[i] > highest) {    
                    highest = grades[i];    
                    topStudent = names[i];    
                }    
                if (grades[i] < lowest) {    
                    lowest = grades[i];    
                }    
                if (grades[i] >= 60) {    
                    passCount++;    
                }    
            }    
         
            System.out.println("\n=== Class Report ===");    
            System.out.println("-----------------------------");    
            System.out.printf("%-15s %s%n", "Name", "Grade");    
            System.out.println("-----------------------------");    
            for (int i = 0; i < numStudents; i++) {    
                String status = grades[i] >= 60 ? "PASS" : "FAIL";    
                System.out.printf("%-15s %.2f (%s)%n", names[i], grades[i], status);    
            }    
            System.out.println("-----------------------------");    
            System.out.printf("Class Average: %.2f%n", total / numStudents);    
            System.out.println("Highest Grade: " + highest + " (" + topStudent + ")");    
            System.out.println("Lowest Grade: " + lowest);    
            System.out.println("Pass Rate: " + passCount + "/" + numStudents +    
                              " (" + (passCount * 100 / numStudents) + "%)");    
         
               
            System.out.println("\n--- Dice Roll Frequency ---");    
            System.out.print("Enter number of rolls: ");    
            int numRolls = scanner.nextInt();    
         
            int[] frequency = new int[6]; // Index 0-5 for dice values 1-6    
         
               
            for (int i = 0; i < numRolls; i++) {    
                int roll = (int)(Math.random() * 6); // 0-5    
                frequency[roll]++;    
            }    
         
            System.out.println("\nDice Roll Results:");    
            System.out.println("Value  Frequency  Bar");    
            for (int i = 0; i < 6; i++) {    
                System.out.printf("  %d      %4d     ", i + 1, frequency[i]);    
                 
                int barLength = frequency[i] * 50 / numRolls; 
                for (int j = 0; j < barLength; j++) {    
                    System.out.print("*");    
                }    
                System.out.println();    
            }    
         
              
            System.out.println("\n--- Bubble Sort Demonstration ---");    
            int[] sortArr = {64, 34, 25, 12, 22, 11, 90};    
            System.out.println("Original array: " + Arrays.toString(sortArr));    
         
            
            int step = 0;    
            for (int i = 0; i < sortArr.length - 1; i++) {    
                for (int j = 0; j < sortArr.length - i - 1; j++) {    
                    if (sortArr[j] > sortArr[j + 1]) {    
                        // Swap    
                        int temp = sortArr[j];    
                        sortArr[j] = sortArr[j + 1];    
                        sortArr[j + 1] = temp;    
                        step++;    
                    }    
                }    
                System.out.println("After pass " + (i + 1) + ": " + Arrays.toString(sortArr));    
            }    
            System.out.println("Sorted array: " + Arrays.toString(sortArr));    
            System.out.println("Total swaps: " + step);    
         
            scanner.close();    
        }    
    }    
