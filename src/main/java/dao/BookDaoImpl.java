package dao;

import model.Book;
import model.BookGenre;
import util.DbUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BookDaoImpl implements BookDao {

    @Override
    public boolean addBook(Book book) {

        String sql = "INSERT INTO books(title, author, genre, price, published_year) VALUES (?, ?, ?, ?, ?)";

        try (Connection connection = DbUtil.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, book.getTitle());
            statement.setString(2, book.getAuthor());


            if (book.getGenre() != null) {
                statement.setString(3, book.getGenre().name());
            } else {
                statement.setNull(3, Types.VARCHAR);
            }

            statement.setDouble(4, book.getPrice());
            statement.setInt(5, book.getPublishedYear());

            int rows = statement.executeUpdate();
            return rows > 0;

        } catch (SQLException e) {
            handleSQLException(e);
            return false;
        }
    }

    @Override
    public List<Book> getAllbooks() {

        List<Book> books = new ArrayList<>();
        String sql = "SELECT * FROM books";

        try (Connection connection = DbUtil.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet rs = statement.executeQuery()) {

            while (rs.next()) {
                Book book = new Book();

                book.setId(rs.getInt("id"));
                book.setTitle(rs.getString("title"));
                book.setAuthor(rs.getString("author"));

                String genreStr = rs.getString("genre");
                if (genreStr != null) {
                    book.setGenre(BookGenre.valueOf(genreStr));
                } else {
                    book.setGenre(null);
                }

                book.setPrice(rs.getDouble("price"));
                book.setPublishedYear(rs.getInt("published_year"));
                book.setCreatedAt(rs.getTimestamp("created_at"));

                books.add(book);
            }

        } catch (SQLException e) {
            handleSQLException(e);
        }

        return books;
    }

    @Override
    public boolean updatebook(Book book) {

        String sql = "UPDATE books SET title=?, author=?, genre=?, price=?, published_year=? WHERE id=?";

        try (Connection connection = DbUtil.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, book.getTitle());
            statement.setString(2, book.getAuthor());


            if (book.getGenre() != null) {
                statement.setString(3, book.getGenre().name());
            } else {
                statement.setNull(3, Types.VARCHAR);
            }

            statement.setDouble(4, book.getPrice());
            statement.setInt(5, book.getPublishedYear());
            statement.setInt(6, book.getId());

            int rows = statement.executeUpdate();
            return rows > 0;

        } catch (SQLException e) {
            handleSQLException(e);
            return false;
        }
    }

    @Override
    public boolean deleteBook(int id) {

        String sql = "DELETE FROM books WHERE id = ?";

        try (Connection connection = DbUtil.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, id);

            int rows = statement.executeUpdate();
            return rows > 0;

        } catch (SQLException e) {
            handleSQLException(e);
            return false;
        }
    }

    private void handleSQLException(SQLException exception) {
        System.err.println("--- SQLException Caught ---");
        System.err.println("SQLState: " + exception.getSQLState());
        System.err.println("Error Code: " + exception.getErrorCode());
        System.err.println("Message: " + exception.getMessage());
        exception.printStackTrace();
    }
}