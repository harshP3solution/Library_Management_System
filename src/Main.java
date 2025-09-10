import DbFactoryClass.DBConnectionFactory;
import MemberRegistration.memberRegistration;

import java.sql.*;
import java.util.Scanner;

import static MemberRegistration.memberRegistration.deleteMember;

public class Main {
    private static Connection con;
    public static void main(String[] args) {
        try {
            con = DBConnectionFactory.getConnection();
            Scanner scanner = new Scanner(System.in);
            memberRegistration member=new memberRegistration(con);
            while (true) {
                System.out.println("\n Library Management System");
                System.out.println("1. Add Book");
                System.out.println("2. MemberRegistration");
                System.out.println("3. updateMember");
                System.out.println("4. View All Books");
                System.out.println("5. Delete Book");
                System.out.println("6. Delete Member");
                System.out.println("7. Exit");
                System.out.print("Enter your choice: ");
                int choice = Integer.parseInt(scanner.nextLine());
                switch (choice) {
                    case 1:
                        addBook(scanner);
                        break;
                    case 2:
                        memberRegistration.registerMember(scanner);
                        break;
                    case 3:
                        memberRegistration.updateMember(scanner);
                    case 4:
                        viewBooks();
                        break;
                    case 5:
                        delete(scanner);
                        break;
                    case 6:
                        deleteMember(scanner);
                        break;
                    case 7:
                        System.out.println("Exiting system...");
                        con.close();
                        return;
                    default:
                        System.out.println("Invalid choice. Try again.");
                }
            }

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void addBook(Scanner scanner) {
        try {
            while (true) {
                System.out.print("\nEnter book details:");
                System.out.print("\nEnter title: ");
                String title = scanner.nextLine();
                System.out.print("Enter author: ");
                String author = scanner.nextLine();
                System.out.print("Enter ISBN: ");
                String isbn = scanner.nextLine();
                System.out.print("Enter price: ");
                double price = Double.parseDouble(scanner.nextLine());
                String sql = "INSERT INTO books (title, author, isbn, price) VALUES (?, ?, ?, ?)";
                PreparedStatement ps = con.prepareStatement(sql);
                ps.setString(1, title);
                ps.setString(2, author);
                ps.setString(3, isbn);
                ps.setDouble(4, price);
                int rowsInserted = ps.executeUpdate();
                if (rowsInserted > 0) {
                    System.out.println("Book added successfully!");

                }
                System.out.print("Do you want to add another book? (yes/no): ");
                String answer = scanner.nextLine().trim().toLowerCase();
                if (!answer.equals("yes") && !answer.equals("y")) {
                    break;
                }
            }
        } catch (SQLException e) {
            System.out.println("Error adding book: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Invalid price input. Please enter a valid number.");
        }
    }

    public static void viewBooks() {
        try {
            String sql = "SELECT * FROM books";
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            System.out.println("\nBook List:");
            while (rs.next()) {
                System.out.printf("ID: %d | Title: %s | Author: %s | ISBN: %s | Price: ₹%.2f\n",
                        rs.getInt("id"),
                        rs.getString("title"),
                        rs.getString("author"),
                        rs.getString("isbn"),
                        rs.getDouble("price"));
            }

        } catch (SQLException e) {
            System.out.println("Error fetching books: " + e.getMessage());
        }
    }
    public static void delete(Scanner scanner) {
        try {
            String sql = "DELETE FROM books WHERE id = ?";
            while(true){
                System.out.println("Enter the Book_Id you want to delete: ");
                int id=Integer.parseInt(scanner.nextLine());
                PreparedStatement pst =con.prepareStatement(sql);
                pst.setInt(1,id);
                int rowsDeleted = pst.executeUpdate();
                if (rowsDeleted > 0) {
                    System.out.println("Book deleted successfully!");
                }

            }
        }
        catch (SQLException e) {
            System.out.println("Error deleting book: " + e.getMessage());
        }
    }
}
