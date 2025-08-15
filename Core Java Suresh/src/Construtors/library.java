package Construtors;

/**
 Task 1: Library Book System
 Create a Book class with the following specifications:
 1. Instance Variables:
 – title (String)
 – author (String)
 – isbn (String)
 – yearPublished (int)
 – isAvailable (boolean)
 2. Constructors:
 – A default constructor that sets isAvailable to true and other fields to default
 values
 – A parameterized constructor that takes all fields except isAvailable (set to
 true by default)
 – A copy constructor that creates a new Book object with the same field values
 as an existing Book object
 3. Methods:
 – Getter and setter methods for all instance variables
 – void borrowBook(): Sets isAvailable to false
 – void returnBook(): Sets isAvailable to true
 – String getBookInfo(): Returns a formatted string with all book
 information
 Create a Library class that manages multiple Book objects. Implement methods to add
 books, remove books, and display all books in the library.
 */
public class library {
    String title;
    String author;
    String isbn;
    int yearPublished;
    boolean isAvailable=true;
    public static void main(String[] args) {

    }
}
