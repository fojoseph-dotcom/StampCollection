package ui;

import model.StampCollection;
import persistence.JsonReader;
import persistence.JsonWriter;
import model.StampBook;
import model.Stamp;
import model.Page;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import java.util.Scanner;

// Credit of code to the JsonSerializationDemo project provided by CPSC 210 UBCV

// represents the user interface for the project

public class LogginStamp {

    private static final String JSON_STORE = "./data/stampcollection.json";
    private Scanner scanner;
    private StampCollection stampCollection;
    private JsonWriter jsonWriter;
    private JsonReader jsonReader;

    // EFFECTS: creates a new stamp collection with the ability to scan next

    public LogginStamp() throws FileNotFoundException {

        stampCollection = new StampCollection();
        scanner = new Scanner(System.in);
        jsonWriter = new JsonWriter(JSON_STORE);
        jsonReader = new JsonReader(JSON_STORE);
        displayMenu();
    }

    // EFFECTS: displays menu of what the user may want to do

    public void displayMenu() {

        while (true) {
            System.out.println("What would you like to do?");
            System.out.println("A) Update your Collection Name");
            System.out.println("B) Add a book to your Collection");
            System.out.println("C) Update a Book in your Collection");
            System.out.println("D) Search for a Stamp by its Scott number");
            System.out.println("E) Look at all the Book's in my Collection");
            System.out.println("F) Quit the Program");
            System.out.println("G) Save stamp collection to file");
            System.out.println("H) Load stamp collection from file");

            String option = scanner.next();
            System.out.println("you selected: " + option);

            if (option.equals("F")) {
                System.out.println("Exiting the program. Goodbye!");
                return;
            }

            handleInput(option);

        }
    }

    // EFFECTS: gives user options
    @SuppressWarnings("methodlength")
    private void handleInput(String option) {
        switch (option.toUpperCase()) {
            case "A":
                updateCollection();
                break;
            case "B":
                addBookToCollection();
                break;
            case "C":
                updateBookInCollection();
                break;
            case "D":
                searchForStamp();
                break;
            case "E":
                lookAtBooks();
                break;
            case "F":
                System.out.println("Exiting the program. Goodbye!");
                return;
            case "G":
                saveStampCollection();
                break;
            case "H":
                loadStampCollection();
                break;
            default:
                System.out.println("Invalid: Choose A, B, C, D, E, F, G, or H");
                displayMenu();
                break;
        }

    }

    // MODIFIES: name of Collection
    // EFFECTS: Let's user choose name
    public void updateCollection() {
        System.out.println("What would you like to rename your Collection to?");

        String newName = scanner.next();
        System.out.println("Renaming to " + newName + " ...");

        handleInput2(newName);
    }

    private void handleInput2(String newName) {
        stampCollection.setCollectionName(newName);
        System.out.println("Renamed your Collection to " + newName);
        displayMenu();
    }

    public void addBookToCollection() {

        // I'd like to make sure that the user inputs an integer for page count. idk how
        // to yet though.

        System.out.println("What is your new Book called?");
        String newBookName = scanner.next();
        stampCollection.addStampBook(new StampBook().setBookName(newBookName));

        // setting the new book name and adding the book to the collection

        System.out.println("How many pages does your book have? Please enter a whole number.");
        int bookPageCount = scanner.nextInt();
        stampCollection.getBooks().get(stampCollection.getBooks().size() - 1).addPagesToBook(bookPageCount);

        // adding number of given pages to book

        System.out.println(
                newBookName + " has now been created with " + bookPageCount + "pages and added to your Collection");

        displayMenu();
    }

    // MODIFIES: collection
    // EFFECTS: the book chosen
    public void updateBookInCollection() {

        // I would like to make an exception here to make sure the book actually exists.

        System.out.println("What book would you like to update?");

        String bookToEdit = scanner.next();
        StampBook book = findBook(bookToEdit);

        System.out.println("What would you like to do to your book?");
        System.out.println("A: Select a page to add or see stamps");
        System.out.println("B: Mark this book as complete/uncompleted");

        String option2 = scanner.next();

        handleInput3(book, option2);

    }

    // EFFECTS: finds book by number and gives back book
    public StampBook findBook(String bnn) {
        for (StampBook book : stampCollection.getBooks()) {
            if (book.getBookName().equals(bnn)) {
                return book;
            }
        }
        return null;
    }

    // EFFECTS: handles the third potential inout

    private void handleInput3(StampBook book, String option2) {

        switch (option2.toUpperCase()) {
            case "A":
                selectPage(book);
                break;
            case "B":
                markThisBook(book);
                break;
            default:
                System.out.println("Invalid: Choose A, B, or C.");
                displayMenu();
                break;
        }

    }

    // maybe be able to remove stamps here.

    // EFFECTS: gives user option to get page number
    public void selectPage(StampBook book) {
        System.out.println("What's the page number?");
        int pageNum = scanner.nextInt();
        Page page = book.getPageByNumber(pageNum);
        optionsForPage(page);

    }

    // EFFECTS: represents the options that a user can do to pages

    public void optionsForPage(Page page) {

        System.out.println("Would you like to add a stamp or see a list of stamp numbers?");
        System.out.println("A: Add");
        System.out.println("B: See");

        String option3 = scanner.next();

        handleInput4(option3, page);

    }

    // EFFECTS: represents the options you can do with fourth input

    void handleInput4(String option3, Page page) {

        switch (option3.toUpperCase()) {
            case "A":
                addStamps(page);
                break;
            case "B":
                seeStamps(page);
                break;
            default:
                System.out.println("Invalid: Choose A or B");
                displayMenu();
                break;
        }

    }

    // EFFECTS: add a stmap to a page

    public void addStamps(Page page) {

        System.out.println("Please give me the Scott Number of the stamp you want to add.");
        double scott = scanner.nextInt();
        page.addStamp(new Stamp().assignScott(scott));
        System.out.println("This stamp has been added.");
        displayMenu();

    }

    // EFFECTS: see stamps in a page

    public void seeStamps(Page page) {

        List<Double> scottNumbers = getScottNumbers(page.getStamps());
        System.out.println("Here is a list of your Scott Numbers:" + scottNumbers);
        displayMenu();

    }

    // EFFECTS: get the scott number from a stamp in a page

    public List<Double> getScottNumbers(List<Stamp> stamps) {
        List<Double> scottNumbers = new ArrayList<>();

        for (Stamp stamp : stamps) {
            scottNumbers.add(stamp.getScott());
        }

        return scottNumbers;
    }

    // EFFECTS: mark this book as complete or uncomplete

    public void markThisBook(StampBook book) {
        System.out.println("What would you like to mark this book as? complete/uncompleted");
        String currentStatus = scanner.next();
        book.setStatus(currentStatus);
        System.out.println("Your book has been set.");
        displayMenu();
    }

    // EFFECTS: search for a stamp
    public void searchForStamp() {
        System.out.println("What is the scott number of the stamp you are looking for?");
        Double scottt = scanner.nextDouble();
        List<String> realLocation = findStampLocation(scottt);
        System.out.println("Here are the locations:" + realLocation);
        displayMenu();

    }

    // EFFECTS: find a stamp location
    public List<String> findStampLocation(Double scottNumber) {
        List<String> locations = new ArrayList<>();
        for (StampBook book : stampCollection.getBooks()) {
            List<Page> pages = book.getPages();
            for (int currentPage = 0; currentPage < pages.size(); currentPage++) {
                Page page = pages.get(currentPage);
                for (Stamp stamp : page.getStamps()) {
                    if (stamp.getScott() == scottNumber) {
                        locations.add(book.getBookName() + " in page " + (currentPage + 1));
                    }
                }
            }
        }
        return locations;
    }

    // EFFECTS: look at books in a collection
    public void lookAtBooks() {
        System.out.println(getBookNames(stampCollection));
        displayMenu();
    }

    // EFFECTS: get book names in a collection
    public List<String> getBookNames(StampCollection sc) {
        List<String> bookNames = new ArrayList<>();
        List<StampBook> books = sc.getBooks();
        for (StampBook book : books) {
            bookNames.add(book.getBookName());
        }
        return bookNames;
    }

    // EFFECTS: saves the Stamp Collection

    private void saveStampCollection() {
        try {
            jsonWriter.open();
            jsonWriter.write(stampCollection);
            jsonWriter.close();
            System.out.println("Saved " + stampCollection.getCollectionName() + " to " + JSON_STORE);
        } catch (FileNotFoundException e) {
            System.out.println("Unable to write to file: " + JSON_STORE);
        }
    }

    // EFFECTS: loads the Stamp Collection

    private void loadStampCollection() {
        try {
            stampCollection = jsonReader.read();
            System.out.println("Loaded " + stampCollection.getCollectionName() + " from " + JSON_STORE);
        } catch (IOException e) {
            System.out.println("Unable to read from file: " + JSON_STORE);
        }
    }

    // EFFECTS: Run's the main
    public static void main(String[] args) throws FileNotFoundException {
        new LogginStamp();
    }
}
