import java.util.Scanner;

public class StudentRecordSystem {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] studentID;
        String[] studentName;
        int[][] quizScores;
        int studentCount = 0;
        int maxStudents;

        System.out.println("==========================================");
        System.out.println("==== STUDENT RECORD MANAGEMENT SYSTEM ====");
        System.out.println("==========================================");

        System.out.println("\nWelcome!");
        while (true) {
            System.out.print("Enter the number of students (max 50): ");
            maxStudents = scanner.nextInt();
            if (maxStudents > 50) {
                System.out.println(" Invalid! Maximum of 50 students only.");
            } else {
                break;
            }
            scanner.nextLine();
        }

        studentID = new int[maxStudents];
        studentName = new String[maxStudents];
        quizScores = new int[maxStudents][3];

        boolean running = true;
        while (running) {
            System.out.println("\n====== Select Menu ======");
            System.out.println(" [1] - Add Student Record ");
            System.out.println(" [2] - Display All Records ");
            System.out.println(" [3] - Search Student by ID ");
            System.out.println(" [4] - Update Student Scores ");
            System.out.println(" [5] - Display Class Statistics ");
            System.out.println(" [6] - Display Top Performers ");
            System.out.println(" [7] - Exit ");
            System.out.print("Select 1-7: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    if (studentCount < maxStudents) {
                        System.out.println("\n--- ADD STUDENT RECORD ---");

                        int id;
                        while (true) {
                            System.out.print("Enter Student ID (5-digit number): ");
                            id = scanner.nextInt();
                            scanner.nextLine();

                            if (id >= 10000 && id <= 99999) {
                                boolean idExists = false;
                                for (int i = 0; i < studentCount; i++) {
                                    if (studentID[i] == id) {
                                        idExists = true;
                                        break;
                                    }
                                }

                                if (idExists) {
                                    System.out.println("ID already exists! Enter a unique ID.");
                                } else {
                                    break;
                                }
                            } else {
                                System.out.println("Invalid ID! Enter exactly 5 digits.");
                            }
                        }
                        studentID[studentCount] = id;

                        System.out.print("Enter Student Name: ");
                        studentName[studentCount] = scanner.nextLine();

                        System.out.println("Enter 3 quiz scores:");
                        for (int i = 0; i < 3; i++) {
                            System.out.print("Quiz " + (i + 1) + ": ");
                            quizScores[studentCount][i] = scanner.nextInt();
                        }
                        scanner.nextLine();

                        System.out.println("Student record added successfully!");

                        studentCount++;
                    } else {
                        System.out.println("No more space to add students!");
                    }
                    break;

                case 2:
                    System.out.println("\n--- DISPLAY ALL RECORDS ---");

                    if (studentCount == 0) {
                        System.out.println("No records to display.");
                    } else {
                        System.out.println("==================================================================");
                        System.out.println(" ID\t       Name\t\t  Quiz1\t  Quiz2\t  Quiz3\t  Average\tRemarks");
                        System.out.println("==================================================================");

                        for (int i = 0; i < studentCount; i++) {
                            int quiz1 = quizScores[i][0];
                            int quiz2 = quizScores[i][1];
                            int quiz3 = quizScores[i][2];

                            int total = quiz1 + quiz2 + quiz3;
                            double average = total / 3.0;

                            String remark;
                            if (average >= 60) {
                                remark = "PASSED";
                            } else {
                                remark = "FAILED";
                            }

                            System.out.printf("%d\t\t%s\t\t\t%d\t\t%d\t\t%d\t\t%.2f\t\t%s%n",
                                    studentID[i], studentName[i], quiz1, quiz2, quiz3, average, remark);
                        }
                    }
                    break;

                case 3:
                    System.out.println("\n--- SEARCH STUDENT BY ID ---");

                    if (studentCount == 0) {
                        System.out.println("No students in the system yet.");
                    } else {
                        System.out.print("Enter Student ID to search: ");
                        int searchID = scanner.nextInt();
                        scanner.nextLine();

                        boolean found = false;

                        for (int i = 0; i < studentCount; i++) {
                            if (studentID[i] == searchID) {
                                System.out.println("\n=== STUDENT FOUND ===");
                                System.out.println("ID: " + studentID[i]);
                                System.out.println("Name: " + studentName[i]);
                                System.out.println("Quiz 1: " + quizScores[i][0]);
                                System.out.println("Quiz 2: " + quizScores[i][1]);
                                System.out.println("Quiz 3: " + quizScores[i][2]);

                                int total = quizScores[i][0] + quizScores[i][1] + quizScores[i][2];
                                double average = total / 3.0;
                                System.out.printf("Average: %.2f%n", average);

                                if (average >= 60) {
                                    System.out.println("Remarks: PASSED");
                                } else {
                                    System.out.println("Remarks: FAILED");
                                }

                                found = true;
                                break;
                            }
                        }

                        if (found == false) {
                            System.out.println("Student with ID " + searchID + " not found.");
                        }
                    }
                    break;

                case 4:
                    System.out.println("\n--- UPDATE STUDENT SCORES ---");

                    if (studentCount == 0) {
                        System.out.println("No students in the system yet.");
                    } else {
                        System.out.print("Enter Student ID to update: ");
                        int updateID = scanner.nextInt();
                        scanner.nextLine();

                        boolean found = false;
                        int studentIndex = -1;

                        for (int i = 0; i < studentCount; i++) {
                            if (studentID[i] == updateID) {
                                found = true;
                                studentIndex = i;
                                break;
                            }
                        }

                        if (found) {
                            System.out.println("\nStudent: " + studentName[studentIndex]);
                            System.out.println("Current scores: " +
                                    quizScores[studentIndex][0] + ", " +
                                    quizScores[studentIndex][1] + ", " +
                                    quizScores[studentIndex][2]);

                            System.out.println("\nEnter new quiz scores:");
                            System.out.print("New Quiz 1 score: ");
                            quizScores[studentIndex][0] = scanner.nextInt();
                            System.out.print("New Quiz 2 score: ");
                            quizScores[studentIndex][1] = scanner.nextInt();
                            System.out.print("New Quiz 3 score: ");
                            quizScores[studentIndex][2] = scanner.nextInt();
                            scanner.nextLine();

                            System.out.println("Scores updated successfully!");

                            System.out.println("\nUpdated scores: " +
                                    quizScores[studentIndex][0] + ", " +
                                    quizScores[studentIndex][1] + ", " +
                                    quizScores[studentIndex][2]);

                            int total = quizScores[studentIndex][0] + quizScores[studentIndex][1] + quizScores[studentIndex][2];
                            double average = total / 3.0;
                            System.out.printf("New average: %.2f%n", average);

                        } else {
                            System.out.println("Student with ID " + updateID + " not found.");
                        }
                    }
                    break;

                case 5:
                    System.out.println("\n--- CLASS STATISTICS ---");

                    if (studentCount == 0) {
                        System.out.println("No students in the system yet.");
                    } else {
                        double totalSum = 0;
                        double highestAverage = 0;
                        double lowestAverage = 100;
                        int passCount = 0;
                        int failCount = 0;

                        for (int i = 0; i < studentCount; i++) {
                            int total = quizScores[i][0] + quizScores[i][1] + quizScores[i][2];
                            double average = total / 3.0;

                            totalSum = totalSum + average;

                            if (average >= 60) {
                                passCount++;
                            } else {
                                failCount++;
                            }

                            if (average > highestAverage) {
                                highestAverage = average;
                            }

                            if (average < lowestAverage) {
                                lowestAverage = average;
                            }
                        }

                        double classAverage = totalSum / studentCount;

                        System.out.println("==================================");
                        System.out.println("CLASS STATISTICS");
                        System.out.println("==================================");
                        System.out.println("Total number of students: " + studentCount);
                        System.out.printf("Class average: %.2f%n", classAverage);
                        System.out.printf("Highest average: %.2f%n", highestAverage);
                        System.out.printf("Lowest average: %.2f%n", lowestAverage);
                        System.out.println("Number of students who PASSED: " + passCount);
                        System.out.println("Number of students who FAILED: " + failCount);
                        System.out.println("==================================");
                    }
                    break;

                case 6:
                    System.out.println("\n--- TOP PERFORMERS ---");

                    if (studentCount == 0) {
                        System.out.println("No students in the system yet.");
                    } else {
                        double[] avg = new double[studentCount];
                        for (int i = 0; i < studentCount; i++) {
                            int total = quizScores[i][0] + quizScores[i][1] + quizScores[i][2];
                            avg[i] = total / 3.0;
                        }

                        for (int i = 0; i < studentCount - 1; i++) {
                            for (int j = i + 1; j < studentCount; j++) {
                                if (avg[i] < avg[j]) {
                                    double tempAvg = avg[i];
                                    avg[i] = avg[j];
                                    avg[j] = tempAvg;

                                    String tempName = studentName[i];
                                    studentName[i] = studentName[j];
                                    studentName[j] = tempName;
                                }
                            }
                        }

                        System.out.println("==========================");
                        System.out.println("TOP 3 PERFORMERS");
                        System.out.println("==========================");

                        int limit = 3;
                        if (studentCount < 3) {
                            limit = studentCount;
                            System.out.println("(Only " + studentCount + " student(s) in system)");
                        }

                        for (int i = 0; i < limit; i++) {
                            System.out.println((i+1) + ". " + studentName[i] + " - Average: " + String.format("%.2f", avg[i]));
                        }
                        System.out.println("==========================");
                    }
                    break;

                case 7:
                    running = false;
                    System.out.println("\nThank you! Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }

        scanner.close();
    }
}