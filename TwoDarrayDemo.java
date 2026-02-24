         
    import java.util.Scanner;    
         
    public class TwoDArrayDemo {    
        public static void main(String[] args) {    
            Scanner scanner = new Scanner(System.in);    
         
            System.out.println("=== 2D Array Demo ===\n");    
         
             
            System.out.println("--- Method 1: Direct Initialization ---");    
            int[][] matrix = {    
                {1, 2, 3},    
                {4, 5, 6},    
                {7, 8, 9}    
            };    
         
            System.out.println("3x3 Matrix:");    
            printMatrix(matrix);    
         
            System.out.println("Rows: " + matrix.length);    
            System.out.println("Columns: " + matrix[0].length);    
            System.out.println("Element at [1][2]: " + matrix[1][2]);    
         
              
            System.out.println("\n--- Method 2: User Input ---");    
            System.out.print("Enter number of rows: ");    
            int rows = scanner.nextInt();    
            System.out.print("Enter number of columns: ");    
            int cols = scanner.nextInt();    
         
            int[][] userMatrix = new int[rows][cols];    
         
            System.out.println("Enter matrix elements:");    
            for (int i = 0; i < rows; i++) {    
                for (int j = 0; j < cols; j++) {    
                    System.out.print("Element [" + i + "][" + j + "]: ");    
                    userMatrix[i][j] = scanner.nextInt();    
                }    
            }    
         
            System.out.println("\nYour matrix:");    
            printMatrix(userMatrix);    
         
             
            System.out.println("--- Sum of All Elements ---");    
            int sum = 0;    
            for (int i = 0; i < rows; i++) {    
                for (int j = 0; j < cols; j++) {    
                    sum += userMatrix[i][j];    
                }    
            }    
            System.out.println("Sum: " + sum);    
         
                
            System.out.println("\n--- Row Sums ---");    
            for (int i = 0; i < rows; i++) {    
                int rowSum = 0;    
                for (int j = 0; j < cols; j++) {    
                    rowSum += userMatrix[i][j];    
                }    
                System.out.println("Row " + i + " sum: " + rowSum);    
            }    
         
        
            System.out.println("\n--- Column Sums ---");    
            for (int j = 0; j < cols; j++) {    
                int colSum = 0;    
                for (int i = 0; i < rows; i++) {    
                    colSum += userMatrix[i][j];    
                }    
                System.out.println("Column " + j + " sum: " + colSum);    
            }    
         
        
            if (rows == cols) {    
                System.out.println("\n--- Transpose ---");    
                int[][] transpose = new int[cols][rows];    
                for (int i = 0; i < rows; i++) {    
                    for (int j = 0; j < cols; j++) {    
                        transpose[j][i] = userMatrix[i][j];    
                    }    
                }    
                System.out.println("Transposed matrix:");    
                printMatrix(transpose);    
            }    
         
  
            System.out.println("--- Maximum Element ---");    
            int maxVal = userMatrix[0][0];    
            int maxRow = 0, maxCol = 0;    
            for (int i = 0; i < rows; i++) {    
                for (int j = 0; j < cols; j++) {    
                    if (userMatrix[i][j] > maxVal) {    
                        maxVal = userMatrix[i][j];    
                        maxRow = i;    
                        maxCol = j;    
                    }    
                }    
            }    
            System.out.println("Maximum value: " + maxVal + " at position [" + maxRow + "][" + maxCol + "]");    
         
             
            if (rows == cols) {    
                System.out.println("\n--- Diagonal Sums ---");    
                int primaryDiagonal = 0;    
                int secondaryDiagonal = 0;    
                for (int i = 0; i < rows; i++) {    
                    primaryDiagonal += userMatrix[i][i];    
                    secondaryDiagonal += userMatrix[i][rows - 1 - i];    
                }    
                System.out.println("Primary diagonal sum: " + primaryDiagonal);    
                System.out.println("Secondary diagonal sum: " + secondaryDiagonal);    
            }    
         
            scanner.close();    
        }    
         
         
        public static void printMatrix(int[][] matrix) {    
            for (int i = 0; i < matrix.length; i++) {    
                for (int j = 0; j < matrix[i].length; j++) {    
                    System.out.printf("%4d", matrix[i][j]);    
                }    
                System.out.println();    
            }    
            System.out.println();    
        }    
    }    
