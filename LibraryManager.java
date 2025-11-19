import java.sql.*;

public class LibraryManager {
    private static final String URL ="jdbc:mysql://localhost:3306/library_db";



 
    private static final String USER = "root";
    private static final String PASSWORD = "413512";

    public static void main(String[] args) {
        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD)) {
            addBook(conn, "The Alchemist", "Paulo Coelho", "Fiction", true);
            updateAvailability(conn, 1, false);
            listBooks(conn);
            deleteBook(conn, 1);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    static void addBook(Connection conn, String title, String author, String genre, boolean available) throws SQLException {
        String sql = "INSERT INTO books (title, author, genre, available) VALUES (?, ?, ?, ?)";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, title);
            stmt.setString(2, author);
            stmt.setString(3, genre);
            stmt.setBoolean(4, available);
            stmt.executeUpdate();
            System.out.println("Book added.");
        }
    }

    static void updateAvailability(Connection conn, int id, boolean available) throws SQLException {
        String sql = "UPDATE books SET available = ? WHERE id = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setBoolean(1, available);
            stmt.setInt(2, id);
            stmt.executeUpdate();
            System.out.println("Availability updated.");
        }
    }

    static void listBooks(Connection conn) throws SQLException {
        String sql = "SELECT * FROM books";
        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                System.out.printf("ID: %d | Title: %s | Author: %s | Genre: %s | Available: %s%n",
                        rs.getInt("id"), rs.getString("title"),
                        rs.getString("author"), rs.getString("genre"),
                        rs.getBoolean("available") ? "Yes" : "No");
            }
        }
    }

    static void deleteBook(Connection conn, int id) throws SQLException {
        String sql = "DELETE FROM books WHERE id = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
            System.out.println("Book deleted.");
        }
    }
}