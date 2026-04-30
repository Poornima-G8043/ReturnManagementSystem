package poo;

import java.sql.*;
import java.util.Scanner;

public class ReturnManagementSystem {

   private static final String URL = System.getenv("DB_URL");
private static final String USER = System.getenv("DB_USER");
private static final String PASS = System.getenv("DB_PASS");

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== PRODUCT RETURN MANAGEMENT SYSTEM =====");
            System.out.println("1. Create Return Case");
            System.out.println("2. View All Return Cases");
            System.out.println("3. Update Return Status");
            System.out.println("4. Process Refund");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1: createReturnCase(sc); break;
                case 2: viewAllReturns(); break;
                case 3: updateStatus(sc); break;
                case 4: processRefund(sc); break;
                case 5:
                    System.out.println("Exiting... Thank You!");
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    // ------------------ SHOW PRODUCT LIST ------------------
    private static void showProducts() throws Exception {
        Connection conn = DriverManager.getConnection(URL, USER, PASS);
        Statement st = conn.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM products");

        System.out.println("\n---- AVAILABLE PRODUCTS ----");
        while (rs.next()) {
            System.out.println(rs.getInt("product_id") + ". " +
                               rs.getString("product_name") +
                               " (Price: " + rs.getDouble("price") + ")");
        }
        conn.close();
    }

    // ------------------ CREATE RETURN CASE ------------------
    private static void createReturnCase(Scanner sc) {
        try (Connection conn = DriverManager.getConnection(URL, USER, PASS)) {

            showProducts(); 

            System.out.print("\nEnter Bill ID: ");
            int billId = sc.nextInt();
            sc.nextLine();

            // Validate bill
            String billQuery = "SELECT * FROM billing WHERE bill_id=?";
            PreparedStatement billPs = conn.prepareStatement(billQuery);
            billPs.setInt(1, billId);
            ResultSet billRS = billPs.executeQuery();

            if (!billRS.next()) {
                System.out.println("❌ Invalid Bill ID! Cannot create return.");
                return;
            }

            int billedProductId = billRS.getInt("product_id");
            System.out.println("Bill contains Product ID: " + billedProductId);

            System.out.print("Enter Product ID to return: ");
            int productId = sc.nextInt();
            sc.nextLine();

            if (productId != billedProductId) {
                System.out.println("❌ Product does not match Bill! Cannot return.");
                return;
            }

            System.out.print("Enter Return Reason: ");
            String reason = sc.nextLine();

            String query = "INSERT INTO returns_up (bill_id, product_id, reason, status, refund_amount) "
                         + "VALUES (?, ?, ?, 'Pending', 0.0)";

            PreparedStatement ps = conn.prepareStatement(query);
            ps.setInt(1, billId);
            ps.setInt(2, productId);
            ps.setString(3, reason);

            ps.executeUpdate();
            System.out.println("✅ Return case created successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ------------------ VIEW RETURNS ------------------
    private static void viewAllReturns() {
        try (Connection conn = DriverManager.getConnection(URL, USER, PASS)) {

            String query = "SELECT r.return_id, r.bill_id, p.product_name, r.reason, r.status, r.refund_amount "
                         + "FROM returns_up r "
                         + "JOIN products p ON r.product_id = p.product_id";

            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(query);

            System.out.println("\n==== ALL RETURN CASES ====");
            while (rs.next()) {
                System.out.println("Return ID: " + rs.getInt("return_id"));
                System.out.println("Bill ID: " + rs.getInt("bill_id"));
                System.out.println("Product: " + rs.getString("product_name"));
                System.out.println("Reason: " + rs.getString("reason"));
                System.out.println("Status: " + rs.getString("status"));
                System.out.println("Refund Amount: " + rs.getDouble("refund_amount"));
                System.out.println("-----------------------------------");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ------------------ UPDATE STATUS ------------------
    private static void updateStatus(Scanner sc) {
        try (Connection conn = DriverManager.getConnection(URL, USER, PASS)) {

            System.out.print("Enter Return ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter new status (Pending/Approved/Rejected): ");
            String status = sc.nextLine();

            String query = "UPDATE returns_up SET status=? WHERE return_id=?";
            PreparedStatement ps = conn.prepareStatement(query);

            ps.setString(1, status);
            ps.setInt(2, id);

            ps.executeUpdate();
            System.out.println("✅ Status updated successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ------------------ PROCESS REFUND ------------------
    private static void processRefund(Scanner sc) {
        try (Connection conn = DriverManager.getConnection(URL, USER, PASS)) {

            System.out.print("Enter Return ID: ");
            int id = sc.nextInt();

            System.out.print("Enter Refund Amount: ");
            double refund = sc.nextDouble();

            String query = "UPDATE returns_up SET refund_amount=?, status='Refunded' WHERE return_id=?";
            PreparedStatement ps = conn.prepareStatement(query);

            ps.setDouble(1, refund);
            ps.setInt(2, id);

            ps.executeUpdate();
            System.out.println("💰 Refund processed successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
