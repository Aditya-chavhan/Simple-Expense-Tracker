package Projects;
import java.io.*;
import java.util.*;

class Expense {
    String category;
    double amount;
    String date;

    Expense(String category, double amount, String date) {
        this.category = category;
        this.amount = amount;
        this.date = date;
    }

    public String toString() {
        return date + " | " + category + " | ₹" + amount;
    }
}

public class SimpleExpenseTracker {

    static ArrayList<Expense> expenses = new ArrayList<>();
    static final String FILE_NAME = "expenses.txt";
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        loadExpenses();

        int choice;

        do {
            System.out.println("EXPENSE TRACKER");
            System.out.println("1. Add Expense");
            System.out.println("2. View Expenses");
            System.out.println("3. Show Total");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    addExpense();
                    break;
                case 2:
                    viewExpenses();
                    break;
                case 3:
                    showTotal();
                    break;
                case 4:
                    saveExpenses();
                    System.out.println("Data saved. Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 4);
    }

    static void addExpense() {
        System.out.print("Enter category: ");
        String category = sc.nextLine();

        System.out.print("Enter amount: ");
        double amount = sc.nextDouble();
        sc.nextLine();

        System.out.print("Enter date (dd-mm-yyyy): ");
        String date = sc.nextLine();

        expenses.add(new Expense(category, amount, date));
        System.out.println("Expense added successfully!");
    }

    static void viewExpenses() {
        if (expenses.isEmpty()) {
            System.out.println("No expenses found.");
        } else {
            System.out.println("Your Expenses:");
            for (Expense e : expenses) {
                System.out.println(e);
            }
        }
    }

    static void showTotal() {
        double total = 0;
        for (Expense e : expenses) {
            total += e.amount;
        }
        System.out.println("Total Expense = ₹" + total);
    }

    static void saveExpenses() {
        try {
            PrintWriter pw = new PrintWriter(new FileWriter(FILE_NAME));
            for (Expense e : expenses) {
                pw.println(e.category + "," + e.amount + "," + e.date);
            }
            pw.close();
        } catch (Exception e) {
            System.out.println("Error saving file!");
        }
    }

    static void loadExpenses() {
        try {
            File file = new File(FILE_NAME);
            if (!file.exists()) return;

            Scanner fileSc = new Scanner(file);
            while (fileSc.hasNextLine()) {
                String[] data = fileSc.nextLine().split(",");

                if (data.length == 3) {
                    expenses.add(new Expense(
                            data[0],
                            Double.parseDouble(data[1]),
                            data[2]
                    ));
                }
            }
            fileSc.close();
        } catch (Exception e) {
            System.out.println("Error loading file!");
        }
    }
}