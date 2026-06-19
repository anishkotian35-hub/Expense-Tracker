import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class DashboardFrame extends JFrame {

    JTextField categoryField;
    JTextField amountField;

    JTextArea area;

    public DashboardFrame() {

        setTitle("Expense Tracker Dashboard");
        setSize(700, 550);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        add(new JLabel("Category"));

        categoryField = new JTextField(10);
        add(categoryField);

        add(new JLabel("Amount"));

        amountField = new JTextField(10);
        add(amountField);

        JButton addBtn = new JButton("Add Expense");
        JButton viewBtn = new JButton("View Expenses");
        JButton deleteBtn = new JButton("Delete Expense");
        JButton searchBtn = new JButton("Search Expense");
        JButton totalBtn = new JButton("Total Expense");
        JButton reportBtn = new JButton("Monthly Report");

        add(addBtn);
        add(viewBtn);
        add(deleteBtn);
        add(searchBtn);
        add(totalBtn);
        add(reportBtn);

        area = new JTextArea(20, 50);
        area.setEditable(false);

        add(new JScrollPane(area));

        addBtn.addActionListener(e -> addExpense());
        viewBtn.addActionListener(e -> viewExpenses());
        deleteBtn.addActionListener(e -> deleteExpense());
        searchBtn.addActionListener(e -> searchExpense());
        totalBtn.addActionListener(e -> totalExpense());
        reportBtn.addActionListener(e -> monthlyReport());

        setVisible(true);
    }

    private void addExpense() {

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps =
                    con.prepareStatement(
                            "INSERT INTO expenses(category,amount,expense_date) VALUES(?,?,CURDATE())");

            ps.setString(1, categoryField.getText());

            ps.setDouble(
                    2,
                    Double.parseDouble(amountField.getText())
            );

            ps.executeUpdate();

            JOptionPane.showMessageDialog(
                    this,
                    "Expense Added Successfully!"
            );

            categoryField.setText("");
            amountField.setText("");

            ps.close();
            con.close();

        } catch (Exception ex) {

            ex.printStackTrace();

            JOptionPane.showMessageDialog(
                    this,
                    ex.getMessage()
            );
        }
    }

    private void viewExpenses() {

        try {

            area.setText("");

            Connection con = DBConnection.getConnection();

            Statement st = con.createStatement();

            ResultSet rs =
                    st.executeQuery(
                            "SELECT * FROM expenses"
                    );

            while (rs.next()) {

                area.append(
                        rs.getInt("id")
                                + " | "
                                + rs.getString("category")
                                + " | ₹"
                                + rs.getDouble("amount")
                                + " | "
                                + rs.getDate("expense_date")
                                + "\n"
                );
            }

            rs.close();
            st.close();
            con.close();

        } catch (Exception ex) {

            ex.printStackTrace();
        }
    }

    private void deleteExpense() {

        String id =
                JOptionPane.showInputDialog(
                        this,
                        "Enter Expense ID"
                );

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps =
                    con.prepareStatement(
                            "DELETE FROM expenses WHERE id=?"
                    );

            ps.setInt(1, Integer.parseInt(id));

            int rows = ps.executeUpdate();

            if (rows > 0) {

                JOptionPane.showMessageDialog(
                        this,
                        "Expense Deleted Successfully!"
                );

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Expense Not Found!"
                );
            }

            ps.close();
            con.close();

        } catch (Exception ex) {

            ex.printStackTrace();
        }
    }

    private void searchExpense() {

        String category =
                JOptionPane.showInputDialog(
                        this,
                        "Enter Category"
                );

        try {

            area.setText("");

            Connection con = DBConnection.getConnection();

            PreparedStatement ps =
                    con.prepareStatement(
                            "SELECT * FROM expenses WHERE category=?"
                    );

            ps.setString(1, category);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                area.append(
                        rs.getInt("id")
                                + " | "
                                + rs.getString("category")
                                + " | ₹"
                                + rs.getDouble("amount")
                                + " | "
                                + rs.getDate("expense_date")
                                + "\n"
                );
            }

            rs.close();
            ps.close();
            con.close();

        } catch (Exception ex) {

            ex.printStackTrace();
        }
    }

    private void totalExpense() {

        try {

            Connection con = DBConnection.getConnection();

            Statement st = con.createStatement();

            ResultSet rs =
                    st.executeQuery(
                            "SELECT SUM(amount) AS total FROM expenses"
                    );

            if (rs.next()) {

                JOptionPane.showMessageDialog(
                        this,
                        "Total Expense: ₹" +
                                rs.getDouble("total")
                );
            }

            rs.close();
            st.close();
            con.close();

        } catch (Exception ex) {

            ex.printStackTrace();
        }
    }

    private void monthlyReport() {

        try {

            area.setText("");

            Connection con = DBConnection.getConnection();

            Statement st = con.createStatement();

            ResultSet rs =
                    st.executeQuery(
                            "SELECT MONTH(expense_date) AS month, " +
                                    "SUM(amount) AS total " +
                                    "FROM expenses " +
                                    "GROUP BY MONTH(expense_date)"
                    );

            area.append("MONTH | TOTAL\n");
            area.append("----------------------\n");

            while (rs.next()) {

                area.append(
                        rs.getInt("month")
                                + " | ₹"
                                + rs.getDouble("total")
                                + "\n"
                );
            }

            rs.close();
            st.close();
            con.close();

        } catch (Exception ex) {

            ex.printStackTrace();
        }
    }
}