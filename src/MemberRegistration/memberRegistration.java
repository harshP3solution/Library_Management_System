package MemberRegistration;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;
public class memberRegistration {
        private static Connection con;
        public memberRegistration(Connection con) {
            this.con= con;
        }
        public static void registerMember(Scanner scanner) {
            try {

                System.out.print("Enter Member ID: ");
                String memberId = scanner.nextLine().toUpperCase();
                System.out.print("Enter Name: ");
                String name = scanner.nextLine();
                System.out.print("Enter Aadhaar Number (12 digits): ");
                String aadhaar = scanner.nextLine();
                if (!aadhaar.matches("\\d{12}")) {
                    System.out.println("Invalid Aadhaar Number. Must be 12 digits.");
                    return;
                }
                System.out.print("Enter Address: ");
                String address = scanner.nextLine();
                System.out.print("Enter Phone Number (10 digits): ");
                String phone = scanner.nextLine();
                if (!phone.matches("\\d{10}")) {
                    System.out.println("Invalid Phone Number. Must be 10 digits.");
                    return;
                }
                System.out.print("Enter Membership Fees: ");
                double fees = Double.parseDouble(scanner.nextLine());
                String sql = "INSERT INTO members (memberId, aadhaar, name, address, phone, fees) VALUES (?, ?, ?, ?, ?, ?)";
                PreparedStatement stmt = con.prepareStatement(sql);
                stmt.setString(1, memberId);
                stmt.setString(2, aadhaar);
                stmt.setString(3, name);
                stmt.setString(4, address);
                stmt.setString(5, phone);
                stmt.setDouble(6, fees);

                int rowsInserted = stmt.executeUpdate();
                if (rowsInserted > 0) {
                    System.out.println("Member registered successfully!");
                }

            } catch (SQLException e) {
                System.out.println("Error registering member: " + e.getMessage());
            } catch (NumberFormatException e) {
                System.out.println("Invalid fee input. Please enter a valid number.");
            }
        }
        public static void updateMember(Scanner scanner) {
            try {
                System.out.print("Enter Member ID: ");
                String memberId = scanner.nextLine().toUpperCase();
                System.out.print("Enter Name: ");
                String name = scanner.nextLine();
                System.out.print("Enter Aadhaar Number (12 digits): ");

                String aadhaar = scanner.nextLine();
                System.out.print("Enter Address: ");
                String address = scanner.nextLine();
                System.out.print("Enter Phone Number (10 digits): ");
                String phone = scanner.nextLine();
                System.out.print("Enter Membership Fees: ");
                double fees = Double.parseDouble(scanner.nextLine());
                String sql = "UPDATE members SET name = ?, aadhaar = ?, address = ?, phone = ?, fees = ? WHERE memberId = ?";
                PreparedStatement ps=con.prepareStatement(sql);
                ps.setString(1, name);
                ps.setString(2, aadhaar);
                ps.setString(3, address);
                ps.setString(4, phone);
                ps.setDouble(5, fees);
                ps.setString(6, memberId);
                int rowsUpdated = ps.executeUpdate();
                if (rowsUpdated > 0) {
                    System.out.println("Member updated successfully!!!");
                }
                else {
                    System.out.println("Member not updated!!!");
                }

            }
            catch (NumberFormatException e) {
                System.out.println("Invalid fee input. Please enter a valid number.");
            }
            catch (SQLException e) {
                System.out.println(e.getMessage());
            }
        }
        public static void deleteMember(Scanner scanner) {
            try {
                while (true) {
                    System.out.println("Enter the Book_Id you want to delete: ");
                    String memberId = scanner.next();
                    String sql = "DELETE FROM members WHERE memberId = ?";
                    PreparedStatement pst = con.prepareStatement(sql);
                    pst.setString(1, memberId);
                    int rowsDeleted = pst.executeUpdate();
                    if (rowsDeleted > 0) {
                        System.out.println("Book deleted successfully!");
                    }
                }
            }
            catch (SQLException e) {
                System.out.println(e.getMessage());
            }
        }
}





