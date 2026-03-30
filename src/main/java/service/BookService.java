package service;

import dao.BookDao;
import dao.BookDaoImpl;
import model.Book;
import model.BookGenre;

import java.util.List;

public class BookService {

    private final BookDao bookDao;

    public BookService() {
        this.bookDao = new BookDaoImpl();
    }


    public void showAllBooks() {
        List<Book> books = bookDao.getAllbooks();

        if (books.isEmpty()) {
            System.out.println("No books found. Add one to get started.");
        } else {
            System.out.println("Your book list:");

            for (Book book : books) {
                System.out.println(book);
            }
            System.out.println("-- -- -- -- -- \n");
        }
    }


    public void addBook(String title, String author, BookGenre genre, double price, int year) {

        if (title == null || title.trim().isEmpty()) {
            System.err.println("Error: Title cannot be empty");
            return;
        }

        if (author == null || author.trim().isEmpty()) {
            System.err.println("Error: Author cannot be empty");
            return;
        }


        if (genre == null) {
            genre = BookGenre.FICTION;
        }


        if (price < 0) {
            System.err.println("Invalid price. Setting price to 0.");
            price = 0;
        }


        if (year < 0) {
            System.err.println("Invalid year. Setting year to 0.");
            year = 0;
        }

        Book newBook = new Book(title, author, genre, price, year);

        boolean success = bookDao.addBook(newBook);

        if (success) {
            System.out.println("Book created successfully");
        } else {
            System.err.println("Failed to create book. Check your database connection.");
        }
    }


    public void updateBook(int id, String title, String author, BookGenre genre, double price, int year) {

        if (title == null || title.trim().isEmpty()) {
            System.err.println("Error: Title cannot be empty");
            return;
        }

        if (author == null || author.trim().isEmpty()) {
            System.err.println("Error: Author cannot be empty");
            return;
        }

        if (genre == null) {
            genre = BookGenre.FICTION;
        }

        if (price < 0) {
            System.err.println("Invalid price. Setting price to 0.");
            price = 0;
        }

        if (year < 0) {
            System.err.println("Invalid year. Setting year to 0.");
            year = 0;
        }

        Book updateBook = new Book();
        updateBook.setId(id);
        updateBook.setTitle(title);
        updateBook.setAuthor(author);
        updateBook.setGenre(genre);
        updateBook.setPrice(price);
        updateBook.setPublishedYear(year);

        boolean success = bookDao.updatebook(updateBook);

        if (success) {
            System.out.println("Book updated successfully");
        } else {
            System.err.println("Failed to update the book. Check if the ID exists.");
        }
    }


    public void deleteBook(int id) {
        boolean success = bookDao.deleteBook(id);

        if (success) {
            System.out.println("Book deleted successfully");
        } else {
            System.err.println("Failed to delete the book. Check if the ID exists.");
        }
    }
}