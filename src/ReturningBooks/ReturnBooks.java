package ReturningBooks;

import java.sql.*;
import java.util.Scanner;
import FineCalculation.FineCalculator;

public class ReturnBooks {
    private static Connection con;

    public ReturnBooks(Connection connection) {
        ReturnBooks.con = connection;
    }

    public static void returnBook(String memberid, Scanner scanner) {
        try {
            System.out.print("Enter Book ID to return: ");
            int bookid = Integer.parseInt(scanner.nextLine());
            System.out.print("Enter Book Title: ");
            String title = scanner.nextLine();
            System.out.println("Enter Returned Date (YYYY-MM-DD): ");
            String returnedDate = scanner.nextLine();

            // Check if the record exists
            String checkSql = "SELECT * FROM borrowed_books WHERE memberid = ? AND bookid = ?";
            PreparedStatement checkStmt = con.prepareStatement(checkSql);
            checkStmt.setString(1, memberid);
            checkStmt.setInt(2, bookid);
            ResultSet rs = checkStmt.executeQuery();

            if (rs.next()) {
                // Update returned_date
                String updateSql = "UPDATE borrowed_books SET returned_date = ? WHERE memberid = ? AND bookid = ?";
                PreparedStatement updateStmt = con.prepareStatement(updateSql);
                updateStmt.setString(1, returnedDate);
                updateStmt.setString(2, memberid);
                updateStmt.setInt(3, bookid);
                int updatedRows = updateStmt.executeUpdate();

                if (updatedRows > 0) {
                    // Get issued and returned dates for fine calculation
                    String fetchDatesSql = "SELECT issued_date, returned_date, title FROM borrowed_books WHERE memberid = ? AND bookid = ?";
                    PreparedStatement datesStmt = con.prepareStatement(fetchDatesSql);
                    datesStmt.setString(1, memberid);
                    datesStmt.setInt(2, bookid);
                    ResultSet datesRs = datesStmt.executeQuery();

                    if (datesRs.next()) {
                        String issuedDate = datesRs.getString("issued_date");
                        String returned = datesRs.getString("returned_date");
                        String bookTitle = datesRs.getString("title");

                        int fine = FineCalculator.calculateFine(issuedDate, returned);
                        if (fine > 0) {
                            System.out.println("Book returned late. Fine to be paid: ₹" + fine);
                        } else {
                            System.out.println("No fine. Book returned on time.");
                        }

                        // Insert into returned_books
                        String insertSql = "INSERT INTO returned_books (memberid, title, issued_date, returned_date, bookid) VALUES (?, ?, ?, ?, ?)";
                        PreparedStatement insertStmt = con.prepareStatement(insertSql);
                        insertStmt.setString(1, memberid);
                        insertStmt.setString(2, bookTitle);
                        insertStmt.setString(3, issuedDate);
                        insertStmt.setString(4, returned);
                        insertStmt.setInt(5, bookid);
                        int insertedRows = insertStmt.executeUpdate();

                        if (insertedRows > 0) {
                            // Delete from borrowed_books
                            String deleteSql = "DELETE FROM borrowed_books WHERE memberid = ? AND bookid = ?";
                            PreparedStatement deleteStmt = con.prepareStatement(deleteSql);
                            deleteStmt.setString(1, memberid);
                            deleteStmt.setInt(2, bookid);
                            int deletedRows = deleteStmt.executeUpdate();

                            if (deletedRows > 0) {
                                System.out.println("Borrowing record moved to returned_books successfully.");

                              //update books quantity
                                String updateQtySql = "UPDATE books SET quantity = quantity + 1 WHERE id = ?";
                                PreparedStatement updateQtyStmt = con.prepareStatement(updateQtySql);
                                updateQtyStmt.setInt(1, bookid);
                                updateQtyStmt.executeUpdate();

                                System.out.println("Book quantity updated in books table.");
                            } else {
                                System.out.println("Failed to remove record from borrowed_books.");
                            }
                        } else {
                            System.out.println("Failed to move record to returned_books.");
                        }
                    } else {
                        System.out.println("Failed to retrieve dates for fine calculation.");
                    }
                }
            } else {
                System.out.println("No borrowed record found or book already returned.");
            }

        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
