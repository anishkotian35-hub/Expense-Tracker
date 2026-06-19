import java.util.ArrayList;
import java.io.*;

public class ExpenseManager {

    private ArrayList<Expense> expenses;
    private final String FILE_NAME = "expenses.txt";

    public ExpenseManager() {
        expenses = new ArrayList<>();
        loadExpenses();
    }

    public void addExpense(Expense expense) {
        expenses.add(expense);
        saveExpenses();
        System.out.println("Expense Added Successfully!");
    }

    public void viewExpenses() {

        if (expenses.isEmpty()) {
            System.out.println("No Expenses Found.");
            return;
        }

        System.out.println("\n===== EXPENSE LIST =====");

        for (Expense e : expenses) {
            System.out.println(e);
        }
    }

    public void deleteExpense(int id) {

        for (int i = 0; i < expenses.size(); i++) {

            if (expenses.get(i).getId() == id) {

                expenses.remove(i);
                saveExpenses();

                System.out.println("Expense Deleted Successfully!");
                return;
            }
        }

        System.out.println("Expense Not Found.");
    }

    public double getTotalExpense() {

        double total = 0;

        for (Expense e : expenses) {
            total += e.getAmount();
        }

        return total;
    }

    public void searchByCategory(String category) {

    boolean found = false;

    for (Expense e : expenses) {
        if (e.getCategory().equalsIgnoreCase(category)) {
            System.out.println(e);
            found = true;
        }
    }

    if (!found) {
        System.out.println("No expenses found in category: " + category);
    }
}
    private void saveExpenses() {

        try (BufferedWriter writer =
                     new BufferedWriter(new FileWriter(FILE_NAME))) {

            for (Expense e : expenses) {

                writer.write(
                        e.getId() + "," +
                        e.getCategory() + "," +
                        e.getAmount() + "," +
                        e.getDate()
                );

                writer.newLine();
            }

        } catch (IOException e) {

            System.out.println("Error Saving Expenses.");
        }
    }

    private void loadExpenses() {

        File file = new File(FILE_NAME);

        if (!file.exists()) {
            return;
        }

        try (BufferedReader reader =
                     new BufferedReader(new FileReader(FILE_NAME))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split(",");

                if (data.length == 4) {

                    int id = Integer.parseInt(data[0]);
                    String category = data[1];
                    double amount = Double.parseDouble(data[2]);
                    String date = data[3];

                    Expense expense =
                            new Expense(id, category, amount, date);

                    expenses.add(expense);
                }
            }

        } catch (IOException e) {

            System.out.println("Error Loading Expenses.");
        }
    }
}