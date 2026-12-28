
package com.codealpha.app;

import java.util.ArrayList;
import java.util.Scanner;

public class App {

    private static final ArrayList<Task> tasks = new ArrayList<>();

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int choice = 0;

        do {
            System.out.println("\n===== TASK MANAGER =====");
            System.out.println("1. Add Task");
            System.out.println("2. View Tasks");
            System.out.println("3. Mark Task as Completed");
            System.out.println("4. Delete Task");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            if (!scanner.hasNextInt()) {
                System.out.println("Please enter a valid number.");
                scanner.nextLine();
                continue;
            }

            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter task: ");
                    String description = scanner.nextLine();

                    tasks.add(new Task(description));
                    System.out.println("Task added successfully!");
                    break;

                case 2:
                    if (tasks.isEmpty()) {
                        System.out.println("No tasks available.");
                    } else {
                        for (int i = 0; i < tasks.size(); i++) {
                            Task task = tasks.get(i);

                            String status = task.isCompleted()
                                    ? "Completed"
                                    : "Pending";

                            System.out.println(
                                    (i + 1) + ". " +
                                    task.getDescription() +
                                    " [" + status + "]"
                            );
                        }
                    }
                    break;

                case 3:
                    System.out.print("Enter task number to complete: ");
                    int completeIndex = scanner.nextInt();

                    if (completeIndex >= 1 && completeIndex <= tasks.size()) {
                        tasks.get(completeIndex - 1).markCompleted();
                        System.out.println("Task marked as completed!");
                    } else {
                        System.out.println("Invalid task number.");
                    }
                    break;

                case 4:
                    System.out.print("Enter task number to delete: ");
                    int deleteIndex = scanner.nextInt();

                    if (deleteIndex >= 1 && deleteIndex <= tasks.size()) {
                        tasks.remove(deleteIndex - 1);
                        System.out.println("Task deleted successfully!");
                    } else {
                        System.out.println("Invalid task number.");
                    }
                    break;

                case 5:
                    System.out.println("Thank you for using Task Manager!");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }

        } while (choice != 5);

        scanner.close();
    }
}


