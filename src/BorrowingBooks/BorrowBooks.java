package BorrowingBooks;

import java.sql.*;
import java.util.Scanner;

import static java.util.Calendar.DATE;

public class BorrowBooks {
    private static Connection con;

    public BorrowBooks(Connection connection) {
        BorrowBooks.con = connection;
    }


    public static void borrowBook(String memberId, Scanner scanner) {
        try {

            System.out.println("Confirm your Member ID: ");
            String inputMemberId = scanner.nextLine();

            if (!inputMemberId.equals(memberId)) {
                System.out.println("Invalid Input: Member ID does not match.");
                return;
            }

            System.out.print("Enter Book ID: ");
            int bookId = Integer.parseInt(scanner.nextLine());

            System.out.print("Enter Book Title: ");
            String title = scanner.nextLine();

            System.out.print("Enter Issued Date (YYYY-MM-DD): ");
            String issuedDate = scanner.nextLine();

            System.out.print("Enter Returned Date (YYYY-MM-DD): ");
            String returnedDate = scanner.nextLine();

            String sql = "INSERT INTO borrowed_books (memberId, bookId, title, issued_date, returned_date) " +
                    "VALUES (?, ?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, inputMemberId);
            ps.setInt(2, bookId);
            ps.setString(3, title);
            ps.setDate(4, Date.valueOf(issuedDate));
            ps.setDate(5, Date.valueOf(returnedDate));

            int rows = ps.executeUpdate();
            if (rows > 0) {
                System.out.println("Book successfully borrowed and recorded.");
            } else {
                System.out.println(" Failed to borrow the book.");
            }

        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid date format. Use YYYY-MM-DD.");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
