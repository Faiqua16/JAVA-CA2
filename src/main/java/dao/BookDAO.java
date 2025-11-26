package dao;
import java.sql.*;
import java.util.*;

import model.Book;
public class BookDAO {
    private String jdbcURL = "jdbc:mysql://localhost:3306/librarydb";
    private String jdbcUsername = "root";
    private String jdbcPassword = "your_password";
    private Connection jdbcConnection;
    protected void connect() throws SQLException {
        if (jdbcConnection == null || jdbcConnection.isClosed()) {
            try { Class.forName("com.mysql.cj.jdbc.Driver"); }
            catch (ClassNotFoundException e) { throw new SQLException(e); }
            jdbcConnection = DriverManager.getConnection(jdbcURL, jdbcUsername, jdbcPassword);
        }
    }
    protected void disconnect() throws SQLException {
        if (jdbcConnection != null && !jdbcConnection.isClosed()) jdbcConnection.close();
    }
    public boolean insertBook(Book book) throws SQLException {
        String sql = "INSERT INTO books (title, author, category, status) VALUES (?, ?, ?, ?)";
        connect();
        PreparedStatement statement = jdbcConnection.prepareStatement(sql);
        statement.setString(1, book.getTitle());
        statement.setString(2, book.getAuthor());
        statement.setString(3, book.getCategory());
        statement.setString(4, book.getStatus());
        boolean rowInserted = statement.executeUpdate() > 0;
        statement.close(); disconnect();
        return rowInserted;
    }
    public List<Book> listAllBooks() throws SQLException {
        List<Book> listBook = new ArrayList<>();
        String sql = "SELECT * FROM books";
        connect();
        Statement statement = jdbcConnection.createStatement();
        ResultSet resultSet = statement.executeQuery(sql);
        while (resultSet.next()) {
            int id = resultSet.getInt("id");
            String title = resultSet.getString("title");
            String author = resultSet.getString("author");
            String category = resultSet.getString("category");
            String status = resultSet.getString("status");
            Book book = new Book(id, title, author, category, status);
            listBook.add(book);
        }
        resultSet.close(); statement.close(); disconnect();
        return listBook;
    }
    public Book getBook(int id) throws SQLException {
        Book book = null;
        String sql = "SELECT * FROM books WHERE id = ?";
        connect();
        PreparedStatement statement = jdbcConnection.prepareStatement(sql);
        statement.setInt(1, id);
        ResultSet resultSet = statement.executeQuery();
        if (resultSet.next()) {
            String title = resultSet.getString("title");
            String author = resultSet.getString("author");
            String category = resultSet.getString("category");
            String status = resultSet.getString("status");
            book = new Book(id, title, author, category, status);
        }
        resultSet.close(); statement.close(); disconnect();
        return book;
    }
    public boolean updateBook(Book book) throws SQLException {
        String sql = "UPDATE books SET title = ?, author = ?, category = ?, status = ? WHERE id = ?";
        connect();
        PreparedStatement statement = jdbcConnection.prepareStatement(sql);
        statement.setString(1, book.getTitle());
        statement.setString(2, book.getAuthor());
        statement.setString(3, book.getCategory());
        statement.setString(4, book.getStatus());
        statement.setInt(5, book.getId());
        boolean rowUpdated = statement.executeUpdate() > 0;
        statement.close(); disconnect();
        return rowUpdated;
    }
    public boolean deleteBook(int id) throws SQLException {
        String sql = "DELETE FROM books WHERE id = ?";
        connect();
        PreparedStatement statement = jdbcConnection.prepareStatement(sql);
        statement.setInt(1, id);
        boolean rowDeleted = statement.executeUpdate() > 0;
        statement.close(); disconnect();
        return rowDeleted;
    }
}
