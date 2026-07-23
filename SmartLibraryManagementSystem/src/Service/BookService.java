package Service;

import Database.DBConnection;
import java.sql.*;
import java.util.Scanner;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class BookService {

    Scanner sc = new Scanner(System.in);

    public void addBook() {

        sc.nextLine();

        System.out.print("Enter Title: ");
        String title = sc.nextLine();

        System.out.print("Enter Author: ");
        String author = sc.nextLine();

        System.out.print("Enter Quantity: ");
        int quantity = sc.nextInt();

        String query =
                "INSERT INTO books(title,author,quantity) VALUES(?,?,?)";

        try {
            Connection con = DBConnection.getConnection();

            PreparedStatement ps =
                    con.prepareStatement(query);

            ps.setString(1, title);
            ps.setString(2, author);
            ps.setInt(3, quantity);

            ps.executeUpdate();

            System.out.println("Book Added Successfully");

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void viewBooks() {

        String query = "SELECT * FROM books";

        try {
            Connection con = DBConnection.getConnection();

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(query);

            while (rs.next()) {

                System.out.println(
                        rs.getInt("book_id") + " | " +
                                rs.getString("title") + " | " +
                                rs.getString("author") + " | " +
                                rs.getInt("quantity")
                );
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void searchBook() {

        sc.nextLine();

        System.out.print("Enter Book Title: ");
        String title = sc.nextLine();

        String query = "SELECT * FROM books WHERE title LIKE ?";

        try {
            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, "%" + title + "%");

            ResultSet rs = ps.executeQuery();

            while(rs.next()) {

                System.out.println(
                        rs.getInt("book_id") + " | " +
                                rs.getString("title") + " | " +
                                rs.getString("author") + " | " +
                                rs.getInt("quantity")
                );
            }

            con.close();

        } catch(Exception e) {
            e.printStackTrace();
        }
    }

    public void updateBook() {

        System.out.print("Enter Book ID: ");
        int id = sc.nextInt();

        System.out.print("Enter New Quantity: ");
        int quantity = sc.nextInt();

        String query =
                "UPDATE books SET quantity=? WHERE book_id=?";

        try {
            Connection con = DBConnection.getConnection();

            PreparedStatement ps =
                    con.prepareStatement(query);

            ps.setInt(1, quantity);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();

            if(rows > 0)
                System.out.println("Book Updated Successfully");
            else
                System.out.println("Book Not Found");

            con.close();

        } catch(Exception e) {
            e.printStackTrace();
        }
    }

    public void deleteBook() {

        System.out.print("Enter Book ID: ");
        int id = sc.nextInt();

        String query =
                "DELETE FROM books WHERE book_id=?";

        try {
            Connection con = DBConnection.getConnection();

            PreparedStatement ps =
                    con.prepareStatement(query);

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if(rows > 0)
                System.out.println("Book Deleted Successfully");
            else
                System.out.println("Book Not Found");

            con.close();

        } catch(Exception e) {
            e.printStackTrace();
        }
    }

    public double calculateFine(LocalDate issueDate) {

        long daysLate =
                ChronoUnit.DAYS.between(
                        issueDate.plusDays(7),
                        LocalDate.now());

        if(daysLate > 0)
            return daysLate * 10;

        return 0;
    }
}