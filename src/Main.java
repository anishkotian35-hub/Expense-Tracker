import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ExpenseManager manager = new ExpenseManager();

        while (true) {

            System.out.println("\n===== EXPENSE TRACKER =====");
            System.out.println("1. Add Expense");
            System.out.println("2. View Expenses");
            System.out.println("3. Delete Expense");
            System.out.println("4. Total Expense");
            System.out.println("5. Search Category");
            System.out.println("6. Exit");

            System.out.print("Choose Option: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Enter Category: ");
                    String category = sc.nextLine();

                    System.out.print("Enter Amount: ");
                    double amount = sc.nextDouble();

                    sc.nextLine();

                    System.out.print("Enter Date (dd-mm-yyyy): ");
                    String date = sc.nextLine();

                    Expense expense =
                            new Expense(id, category, amount, date);

                    manager.addExpense(expense);
                    break;

                case 2:

                    manager.viewExpenses();
                    break;

                case 3:

                    System.out.print("Enter Expense ID to Delete: ");
                    int deleteId = sc.nextInt();

                    manager.deleteExpense(deleteId);
                    break;

                case 4:

                    System.out.println(
                            "Total Expense: ₹" +
                            manager.getTotalExpense()
                    );
                    break;

                case 5:

                    sc.nextLine();

                    System.out.print("Enter Category to Search: ");
                    String searchCategory = sc.nextLine();

                    manager.searchByCategory(searchCategory);
                    break;

                case 6:

                    System.out.println("Thank You!");
                    sc.close();
                    System.exit(0);
                    

                default:

                    System.out.println("Invalid Choice!");
            }
        }
    }
}