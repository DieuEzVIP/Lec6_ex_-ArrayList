package Ex6_Array;

import java.util.ArrayList;
import java.util.Scanner;

public class ex4_To_Do_List_Management {

    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);
        ArrayList<String> tasks = new ArrayList<>();
        int choice;
        do {
            System.out.println("--- To do list menu ---");
            System.out.println("1. Add the new task ");
            System.out.println("2. View all tasks");
            System.out.println("3. Remove a task by index");
            System.out.println("4. Exit");
            System.out.print("Enter your choice : ");
            choice = keyboard.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter new task : ");
                    keyboard.nextLine();
                    String task = keyboard.nextLine();
                    tasks.add(task);
                    System.out.print("Task add complete !!!");
                    break;
                case 2:
                    System.out.print("Your task : ");
                    if (tasks.isEmpty()) {
                        System.out.println("No tasks in the list. ");
                    } else {
                        for (int i = 0; i < tasks.size(); i++) {
                            System.out.println(i + ". " + tasks.get(i));
                        }
                    }
                    break;
                case 3:
                    System.out.println("Enter index of task to remove ");
                    int index = keyboard.nextInt();
                    if (index >= 0 && index < tasks.size()) {
                        tasks.remove(index);
                        System.out.print("Task remove : ");
                    } else {
                        System.out.println("Invalid index!");
                    }
                    break;
                case 4:
                    System.out.println("Exit ");
                    break;
                default:
                    System.out.println("Invalide choice . Try again!");
            }
            
        }
        while (choice != 4);
    }
}