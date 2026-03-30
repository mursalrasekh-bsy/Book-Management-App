package dao;

import model.Book;

import java.util.List;

public interface BookDao {

    boolean addBook(Book book);

    List<Book> getAllbooks();

    boolean updatebook(Book book);

    boolean deleteBook(int id);


}
