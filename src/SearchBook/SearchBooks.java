package SearchBook;
import java.sql.*;
import java.util.Scanner;

public class SearchBooks {
    private static Connection con;

    public SearchBooks(Connection connection) {
        SearchBooks.con = connection;
    }
    public static void searchBook(Scanner scanner) {
        System.out.println("\nSearch Book By:");
        System.out.println("1. Title");
        System.out.println("2. Author");
        System.out.println("3. ISBN");
        System.out.print("Enter choice: ");
        int choice = Integer.parseInt(scanner.nextLine());

        String query = "";
        String searchTerm;

        try {
            switch (choice) {
                case 1:
                    System.out.print("Enter title keyword: ");
                    searchTerm = scanner.nextLine();
                    query = "SELECT * FROM books WHERE title LIKE ?";
                    break;
                case 2:
                    System.out.print("Enter author keyword: ");
                    searchTerm = scanner.nextLine();
                    query = "SELECT * FROM books WHERE author LIKE ?";
                    break;
                case 3:
                    System.out.print("Enter ISBN: ");
                    searchTerm = scanner.nextLine();
                    query = "SELECT * FROM books WHERE isbn = ?";
                    break;
                default:
                    System.out.println("Invalid choice.");
                    return;
            }

            PreparedStatement ps = con.prepareStatement(query);
            if (choice == 3) {
                ps.setString(1, searchTerm); // Exact match for ISBN
            } else {
                ps.setString(1, "%" + searchTerm + "%");
            }

            ResultSet rs = ps.executeQuery();

            System.out.println("\nSearch Results:");
            boolean found = false;
            while (rs.next()) {
                System.out.printf("ID: %d | Title: %s | Author: %s | ISBN: %s | Price: ₹%.2f\n",
                        rs.getInt("id"),
                        rs.getString("title"),
                        rs.getString("author"),
                        rs.getString("isbn"),
                        rs.getDouble("price"));
                found = true;
            }
            if (!found) {
                System.out.println("No matching books found.");
            }

        } catch (SQLException e) {
            System.out.println("Error during search: " + e.getMessage());
        }
    }
}

