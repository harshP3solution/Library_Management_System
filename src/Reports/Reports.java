package Reports;

import java.sql.*;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Reports {
    private static Connection con;

    public Reports(Connection connection) {
        Reports.con = connection;
    }

    public static void borrowedBooksReport() {
        try {
            String sql = "SELECT bookId, memberId, issued_date FROM borrowed_books ";
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            System.out.println(sql);

              System.out.println("\nBorrowed Books (Not Returned):");
            while (rs.next()) {
                System.out.printf("Book ID: %d | Member ID: %s | Issued Date: %s\n",
                        rs.getInt("bookId"),
                        rs.getString("memberId"),
                        rs.getDate("issued_date"));

            }
        } catch (SQLException e) {
            System.out.println("Error fetching borrowed books: " + e.getMessage());
        }
    }

    public static void membersReport() {
        try {
            String sql = "SELECT * FROM members";
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            System.out.println("\nRegistered Members:");
            while (rs.next()) {
                System.out.printf("ID: %s | Name: %s | Phone: %s | Address: %s | Fees: ₹%.2f\n",
                        rs.getString("memberId"),
                        rs.getString("name"),
                        rs.getString("phone"),
                        rs.getString("address"),
                        rs.getDouble("fees"));
            }
        } catch (SQLException e) {
            System.out.println("Error fetching member report: " + e.getMessage());
        }
    }
}
