package dev.assingment;

import model.BookGenre;
import service.BookService;

import java.util.Scanner;

public class Main {


    public static void main(String[] args) {

        BookService service = new BookService();

        try (Scanner scanner = new Scanner(System.in)) {

            boolean running = true;

            while (running) {

                printMenu();

                System.out.println("Choose an option:");
                int choice;

                try {
                    choice = Integer.parseInt(scanner.nextLine());
                } catch (NumberFormatException e) {
                    System.out.println("Invalid input. Please enter a number.");
                    continue;
                }

                switch (choice) {

                    case 1:
                        System.out.println("Enter Book Title:");
                        String title = scanner.nextLine();

                        System.out.println("Enter Book Author:");
                        String author = scanner.nextLine();

                        System.out.println("Choose Genre from this list:");
                        for (BookGenre g : BookGenre.values()) {
                            System.out.println(" -- " + g);
                        }

                        BookGenre genre;
                        try {
                            genre = BookGenre.valueOf(scanner.nextLine().toUpperCase());
                        } catch (IllegalArgumentException e) {
                            System.out.println("Invalid genre. Defaulting to FICTION.");
                            genre = BookGenre.FICTION;
                        }

                        System.out.println("Enter Price:");
                        double price;
                        try {
                            price = Double.parseDouble(scanner.nextLine());
                        } catch (NumberFormatException e) {
                            System.out.println("Invalid price. Setting price to 0.");
                            price = 0;
                        }

                        System.out.println("Enter Published Year:");
                        int year;
                        try {
                            year = Integer.parseInt(scanner.nextLine());
                        } catch (NumberFormatException e) {
                            System.out.println("Invalid year. Setting to 0.");
                            year = 0;
                        }

                        service.addBook(title, author, genre, price, year);
                        break;

                    case 2:
                        service.showAllBooks();
                        break;

                    case 3:
                        System.out.println("Enter ID of the book to update:");
                        int updateId = readIntInput(scanner);
                        if (updateId == -1) break;

                        System.out.println("Enter new title:");
                        String newTitle = scanner.nextLine();

                        System.out.println("Enter new author:");
                        String newAuthor = scanner.nextLine();

                        System.out.println("Enter new genre:");
                        BookGenre newGenre;
                        try {
                            newGenre = BookGenre.valueOf(scanner.nextLine().toUpperCase());
                        } catch (IllegalArgumentException e) {
                            System.out.println("Invalid genre. Defaulting to FICTION.");
                            newGenre = BookGenre.FICTION;
                        }

                        System.out.println("Enter new price:");
                        double newPrice;
                        try {
                            newPrice = Double.parseDouble(scanner.nextLine());
                        } catch (NumberFormatException e) {
                            System.out.println("Invalid price. Setting price to 0.");
                            newPrice = 0;
                        }

                        System.out.println("Enter new published year:");
                        int newYear = readIntInput(scanner);
                        if (newYear == -1) newYear = 0;

                        service.updateBook(updateId, newTitle, newAuthor, newGenre, newPrice, newYear);
                        break;

                    case 4:
                        System.out.println("Enter the ID of the book to delete:");
                        int deleteId = readIntInput(scanner);
                        if (deleteId != -1) {
                            service.deleteBook(deleteId);
                        }
                        break;

                    case 5:
                        running = false;
                        System.out.println("Exiting application. Goodbye!");
                        break;

                    default:
                        System.out.println("Invalid choice. Please choose 1-5.");
                }
            }
        }
    }


    private static int readIntInput(Scanner scanner) {
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Invalid number. Try again.");
            return -1;
        }
    }


    private static void printMenu() {
        System.out.println("\n----- BOOK MENU -----");
        System.out.println("1. Add a New Book");
        System.out.println("2. List All Books");
        System.out.println("3. Update a Book");
        System.out.println("4. Delete a Book");
        System.out.println("5. Exit");
        System.out.println("====================");
    }
}