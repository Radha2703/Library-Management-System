package com.nit.arrayLists;
import java.util.ArrayList;
import java.util.Scanner;

//Main class
public class LibraryManagementSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Library library = new Library();

        while (true) {
            System.out.println("\n---- Library Management System ----");
            System.out.println("1. Add Book");
            System.out.println("2. View Books");
            System.out.println("3. Issue Book");
            System.out.println("4. Return Book");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine(); // clear buffer

            if (choice == 1) {
                System.out.print("Enter Book Title: ");
                String title = sc.nextLine();
                System.out.print("Enter Author Name: ");
                String author = sc.nextLine();
                library.addBook(new Book(title, author));

            } else if (choice == 2) {
                library.viewBooks();

            } else if (choice == 3) {
                System.out.print("Enter Book Title to Issue: ");
                String issueTitle = sc.nextLine();
                library.issueBook(issueTitle);

            } else if (choice == 4) {
                System.out.print("Enter Book Title to Return: ");
                String returnTitle = sc.nextLine();
                library.returnBook(returnTitle);

            } else if (choice == 5) {
                System.out.println("Exiting system...");
                break;

            } else {
                System.out.println("Invalid choice. Try again!");
            }
        }

        sc.close();
    }
}


// Book class
class Book {
    private String title;
    private String author;
    private boolean isIssued;

    public Book(String title, String author) {
        this.title = title;
        this.author = author;
        this.isIssued = false;
    }

    public String getTitle() {
        return title;
    }

    public boolean isIssued() {
        return isIssued;
    }

    public void issue() {
        isIssued = true;
    }

    public void returnBook() {
        isIssued = false;
    }

    @Override
    public String toString() {
        return "Title: " + title + ", Author: " + author +
               ", Status: " + (isIssued ? "Issued" : "Available");
    }
}

// Library class
class Library {
    private ArrayList<Book> books = new ArrayList<>();

    public void addBook(Book book) {
        books.add(book);
        System.out.println("Book added successfully!");
    }

    public void viewBooks() {
        if (books.isEmpty()) {
            System.out.println("No books available.");
            return;
        }
        for (Book book : books) {
            System.out.println(book);
        }
    }

    public Book searchByTitle(String title) {
        for (Book book : books) {
            if (book.getTitle().equalsIgnoreCase(title)) {
                return book;
            }
        }
        return null;
    }

    public void issueBook(String title) {
        Book book = searchByTitle(title);
        if (book == null) {
            System.out.println("Book not found!");
        } else if (book.isIssued()) {
            System.out.println("Book is already issued!");
        } else {
            book.issue();
            System.out.println("Book issued successfully!");
        }
    }

    public void returnBook(String title) {
        Book book = searchByTitle(title);
        if (book == null) {
            System.out.println("Book not found!");
        } else if (!book.isIssued()) {
            System.out.println("This book was not issued.");
        } else {
            book.returnBook();
            System.out.println("Book returned successfully!");
        }
    }
}
