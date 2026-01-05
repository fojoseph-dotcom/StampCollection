package ui;

import model.StampCollection;
import model.Page;
import model.Stamp;
import model.StampBook;
import persistence.JsonReader;
import persistence.JsonWriter;

import java.util.ArrayList;
import java.util.List;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.IOException;

// credit to some of the code to the Oracle Java Documentation website, Digital Ocean website, and users on
// the stack overflow coding help forumns. Credit to the C3-LectureLabStarter in CPSC 210 UBC Vancouver. 

public class StampsGUI {
    private JFrame frame;
    private JTextField collectionNameField;
    private JButton loadButton;
    private JsonReader jsonReader;
    private JsonWriter jsonWriter;
    private StampCollection stampCollection;
    private JPanel mainPanel;

    private static final String JSON_STORE_PATH = "./data/";

    // EFFECTS: provides the starting graphical interface
    public StampsGUI() {

        initializeFrame();

        JPanel inputPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton saveButton = makeSaveButton();
        JButton closeButton = makeCloseButton();
        inputPanel.add(saveButton);
        inputPanel.add(closeButton);

        mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));

        JPanel collectionPanel = new JPanel(new FlowLayout());

        collectionNameField = new JTextField(15);
        collectionPanel.add(collectionNameField);

        JButton loadButton = makeLoadButton();
        collectionPanel.add(loadButton);

        mainPanel.add(collectionPanel);

        frame.add(inputPanel, BorderLayout.NORTH);
        frame.add(mainPanel, BorderLayout.CENTER);
        frame.setVisible(true);
    }

    // EFFECTS: makes a load button and returns it
    public JButton makeLoadButton() {
        loadButton = new JButton("Load Collection");
        loadButton.setPreferredSize(new Dimension(150, 40));
        loadButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                loadCollection();
            }
        });
        return loadButton;
    }

    // EFFECTS: make a close button that does not save the collection, but closes
    // and returns it
    public JButton makeCloseButton() {
        JButton closeButton = new JButton("Close Without Saving");
        closeButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                goToStartScreen();
            }
        });
        return closeButton;
    }

    // EFFECTS: makes a save collection and close button and returns it
    public JButton makeSaveButton() {
        JButton saveButton = new JButton("Save And Close Collection");
        saveButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                saveAndClose();
            }
        });

        return saveButton;
    }

    // EFFECTS: Initializes frame
    // MODIFIES: frame
    public void initializeFrame() {
        frame = new JFrame("Your Stamp Collection");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());
        frame.setSize(800, 600);
    }

    // EFFECTS: Sends user to the first screen/ start screen
    private void goToStartScreen() {
        mainPanel.removeAll();
        collectionNameField.setText("");
        mainPanel.add(collectionNameField);
        mainPanel.add(loadButton);
        frame.revalidate();
        frame.repaint();
    }

    // EFFECTS: Saves data to JSON and closes the application to the start frame
    private void saveAndClose() {
        try {
            jsonWriter.open();
            jsonWriter.write(stampCollection);
            jsonWriter.close();
            JOptionPane.showMessageDialog(frame, "Collection saved successfully.");
            goToStartScreen();
        } catch (IOException e) {
            JOptionPane.showMessageDialog(frame, "Error saving collection: " + e.getMessage());
        }
    }

    // EFFECTS: loads the collection from the file path name, or creates a new
    // collection if not there.
    private void loadCollection() {
        String collectionName = collectionNameField.getText().trim();

        if (collectionName.isEmpty()) {
            JOptionPane.showMessageDialog(frame, "Please enter a non-empty name.");
            return;
        }

        String filePath = JSON_STORE_PATH + collectionName + ".json";
        jsonReader = new JsonReader(filePath);
        jsonWriter = new JsonWriter(filePath);

        try {
            stampCollection = jsonReader.read();
            displayCollection(stampCollection);
        } catch (IOException e) {
            stampCollection = new StampCollection();
            displayCollection(stampCollection);
        }
    }

    // EFFECTS: displays the details of the loaded collection in a new panel with
    // buttons for each book and other options.
    private void displayCollection(StampCollection collection) {
        JPanel bookPanel = makeBookPanel(collection);

        JButton addBookButton = makeAddNewBookButton(collection);
        bookPanel.add(addBookButton);
        JButton findLocationButton = makeFindLocationButton();
        bookPanel.add(findLocationButton);

        mainPanel.removeAll();
        mainPanel.add(bookPanel);
        frame.revalidate();
        frame.repaint();
    }

    // EFFECTS: Set's up the panel that displays all the books
    public JPanel makeBookPanel(StampCollection collection) {
        JPanel bookPanel = new JPanel();
        bookPanel.setLayout(new BoxLayout(bookPanel, BoxLayout.Y_AXIS));

        for (StampBook book : collection.getBooks()) {
            JButton bookButton = new JButton("  - " + book.getBookName());
            bookButton.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    openBook(book); // this is done when button is clicked
                }
            });
            bookPanel.add(bookButton);
        }

        return bookPanel;
    }

    // EFFECTS: makes a find Location Button and returns it
    public JButton makeFindLocationButton() {
        JButton findLocationButton = new JButton(" - FIND A STAMP'S LOCATION");
        findLocationButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                findStamp();
            }
        });
        return findLocationButton;
    }

    // EFFECTS: makes a book button and returns it
    public JButton makeAddNewBookButton(StampCollection collection) {
        JButton addBookButton = new JButton(" - ADD NEW STAMPBOOK (+)");
        addBookButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                addNewStampBook(collection);
            }
        });
        return addBookButton;
    }

    // EFFECTS: Displays the location of a stamp if found, otherwise says it is not
    // found.
    public void findStamp() {
        JPanel locationPanel = new JPanel();
        locationPanel.setLayout(new FlowLayout());

        JTextField scottNumField = new JTextField(10);
        JLabel promptLabel = new JLabel("What is the Scott Number of the Stamp you are looking for?");

        JPanel inputPanel = new JPanel(new GridLayout(2, 2));
        inputPanel.add(promptLabel);
        inputPanel.add(scottNumField);

        JButton findButton = makeFindButton(scottNumField);

        JButton backButton5 = makeBackButtonToMain();

        locationPanel.add(inputPanel);
        locationPanel.add(findButton);
        locationPanel.add(backButton5);

        mainPanel.removeAll();
        mainPanel.add(locationPanel);
        frame.revalidate();
        frame.repaint();
    }

    // EFFECTS: makes a back button to the main frame and returns it
    public JButton makeBackButtonToMain() {
        JButton backButton5 = new JButton("Back");
        backButton5.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                returnToMainCollection();
            }
        });
        return backButton5;
    }

    // EFFECTS: makes a findButton and returns it
    private JButton makeFindButton(JTextField scottNumField) {
        JButton findButton = new JButton("Find");
        findButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    Double scottNum = Double.parseDouble(scottNumField.getText().trim());
                    List<String> stampLocation = findStampLocation(scottNum);
                    if (stampLocation.isEmpty()) {
                        JOptionPane.showMessageDialog(frame, "This stamp is not found in this collection");
                        scottNumField.setText("");
                        returnToMainCollection();
                    } else {
                        JOptionPane.showMessageDialog(frame, "Your stamp is found in " + stampLocation);
                        scottNumField.setText("");
                        returnToMainCollection();
                    }

                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(frame, "Please enter valid numeric values.");
                }
            }
        });
        return findButton;
    }

    // EFFECTS: find a stamps locations
    public List<String> findStampLocation(Double scottNumber) {
        List<String> locations = new ArrayList<>();
        for (StampBook book : stampCollection.getBooks()) {
            List<Page> pages = book.getPages();
            for (int currentPage = 0; currentPage < pages.size(); currentPage++) {
                Page page = pages.get(currentPage);
                for (Stamp stamp : page.getStamps()) {
                    if (scottNumber.equals(stamp.getScott())) {
                        locations.add(book.getBookName() + " in page " + (currentPage + 1));
                    }
                }
            }
        }
        return locations;
    }

    // EFFECTS: Adds a new StampBook to the Collection
    private void addNewStampBook(StampCollection c) {
        JPanel bookPanel = new JPanel();
        bookPanel.setLayout(new FlowLayout());

        JTextField bpcf = new JTextField(10);
        JTextField bookNameField = new JTextField(10);

        JLabel promptLabel = new JLabel("How many pages does your new Stamp Book have?");
        JLabel promptLabel2 = new JLabel("What is the name of your new Stamp Book?");

        JPanel inputPanel = new JPanel(new GridLayout(2, 2));
        inputPanel.add(promptLabel);
        inputPanel.add(bpcf);
        inputPanel.add(promptLabel2);
        inputPanel.add(bookNameField);

        JButton addButton = makeAddBookButton(bpcf, c, bookNameField);
        JButton backButton4 = makeBackButtonToMain();

        bookPanel.add(inputPanel);
        bookPanel.add(addButton);
        bookPanel.add(backButton4);

        mainPanel.removeAll();
        mainPanel.add(bookPanel);
        frame.revalidate();
        frame.repaint();
    }

    // EFFECTS: makes an add button for when you are making a new stampbook and
    // returns the button
    public JButton makeAddBookButton(JTextField bpcf, StampCollection c, JTextField bookNameField) {
        JButton addButton = new JButton("Add");
        addButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    Integer pageCount = Integer.parseInt(bpcf.getText().trim());
                    addOneBook(c, pageCount, bookNameField.getText());

                    bpcf.setText("");
                    bookNameField.setText("");

                    returnToMainCollection();
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(frame, "Please enter valid numeric values.");
                }
            }
        });

        return addButton;
    }

    // EFFECTS: Adds one new StampBook to the Collection
    public void addOneBook(StampCollection collection, Integer pageCount, String bookNameField) {
        StampBook newStampBook = new StampBook();
        newStampBook.addPagesToBook(pageCount);
        newStampBook.setBookName(bookNameField);

        collection.addStampBook(newStampBook);

    }

    // EFFECTS: Opens a book and shows different options
    private void openBook(StampBook book) {
        JPanel bookPanel = new JPanel(new FlowLayout());
        bookPanel.removeAll();

        JButton addStampButton = makeAddStampButton(book);
        bookPanel.add(addStampButton);

        JButton closeButton = makeBackButtonToMain();
        bookPanel.add(closeButton);

        JButton observeButton = makeObserveButton(book);
        bookPanel.add(observeButton);

        mainPanel.removeAll();
        mainPanel.add(bookPanel);
        frame.revalidate();
        frame.repaint();
    }

    // EFFECTS: makes an observe button to see pages and returns it
    public JButton makeObserveButton(StampBook book) {
        JButton observeButton = new JButton("See the pages in this book");
        observeButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                openPages(book);
            }
        });
        return observeButton;
    }

    // EFFECTS: makes a button to add a finalized stamp to a book and returns it
    public JButton makeAddStampButton(StampBook book) {
        JButton addStampButton = new JButton("Add Stamp");
        addStampButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                addStampToBook(book);
            }
        });
        return addStampButton;
    }

    // EFFECTS: Adds a stamp to the selected book
    private void addStampToBook(StampBook book) {

        JPanel stampPanel = new JPanel();
        stampPanel.setLayout(new FlowLayout());

        JTextField pageNumberField = new JTextField(10);
        JTextField scottNumberField = new JTextField(10);

        JLabel promptLabel = new JLabel("What page number do you want to add the stamp to?");
        JLabel promptLabel2 = new JLabel("What is the Scott Number of the Stamp?");

        JPanel inputPanel = new JPanel(new GridLayout(2, 2));
        inputPanel.removeAll();
        inputPanel.add(promptLabel);
        inputPanel.add(pageNumberField);
        inputPanel.add(promptLabel2);
        inputPanel.add(scottNumberField);

        JButton addButton = makeAddNewStampButton(pageNumberField, scottNumberField, book);
        JButton backButton2 = makeBackButtonToBook(book);

        stampPanel.add(inputPanel, BorderLayout.NORTH);
        stampPanel.add(addButton, BorderLayout.CENTER);
        stampPanel.add(backButton2, BorderLayout.SOUTH);

        mainPanel.removeAll();
        mainPanel.add(stampPanel);
        frame.revalidate();
        frame.repaint();
    }

    // EFFECTS: creates a back button to the opened book and returns it
    public JButton makeBackButtonToBook(StampBook book) {
        JButton backButton2 = new JButton("Back");
        backButton2.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                openBook(book);
            }
        });

        return backButton2;
    }

    // EFFECTS: creates a button to got to panel to insert information about a stamp
    // and returns it
    public JButton makeAddNewStampButton(JTextField pageNumberField, JTextField scottNumberField, StampBook book) {
        JButton addButton = new JButton("Add Stamp");
        addButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    Integer pageNumber = Integer.parseInt(pageNumberField.getText().trim());
                    Double scottNumber = Double.parseDouble(scottNumberField.getText().trim());

                    addOneStamp(book, pageNumber, scottNumber);

                    pageNumberField.setText("");
                    scottNumberField.setText("");

                    returnToMainCollection();
                } catch (NumberFormatException e2) {
                    JOptionPane.showMessageDialog(frame, "Please enter valid numeric values.");
                }
            }
        });

        return addButton;
    }

    // EFFECTS: Return to the main current collection view
    private void returnToMainCollection() {
        mainPanel.removeAll();
        displayCollection(stampCollection); // THIS IS FOR THE CURRENTTT COLLECTION. CURRENT!
        frame.revalidate();
        frame.repaint();
    }

    // EFFECTS: Adds a stamp to the selected book and page
    public void addOneStamp(StampBook book, Integer pageNumber, Double scottNumber) {
        Stamp newStamp = new Stamp();
        newStamp.assignScott(scottNumber);

        if (book.getPageByNumber(pageNumber) != null) {
            book.getPageByNumber(pageNumber).addStamp(newStamp);
        } else {
            JOptionPane.showMessageDialog(frame, "Invalid page number.");
        }
    }

    // EFFECTS: Displays the various pages of 1 StampBook. Displays a back button.
    public void openPages(StampBook book) {
        JPanel pagesPanel = makePagePanel(book);

        JPanel leftPanel = new JPanel(new FlowLayout());
        JButton backButton1 = makeBackButtonToBook(book);
        leftPanel.add(backButton1);

        mainPanel.removeAll();
        mainPanel.setLayout(new FlowLayout());
        mainPanel.add(leftPanel);
        mainPanel.add(pagesPanel);

        frame.revalidate();
        frame.repaint();
    }

    // EFFECTS: creates a panel in which all the pages of a book are displayed
    public JPanel makePagePanel(StampBook book) {
        JPanel pagesPanel = new JPanel();
        Integer curr = 1;
        pagesPanel.setLayout(new GridLayout(5, 5, 10, 10));

        for (Page p : book.getPages()) {
            JButton pageButton = new JButton("  - Page " + curr);
            pageButton.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    openPage(p, book);
                }
            });
            pagesPanel.add(pageButton);
            curr++;
        }

        return pagesPanel;
    }

    // EFFECTS: Displays the Stamps (With Images) if any, in that Page. Has a back
    // button.
    public void openPage(Page p, StampBook book) {
        JPanel leftPanel = new JPanel();
        JButton backButton3 = makeBackButtonToPages(book);
        leftPanel.add(backButton3);

        JPanel pagePanel = makeStampPagePanel(p);

        mainPanel.removeAll();
        mainPanel.setLayout(new FlowLayout());
        mainPanel.add(leftPanel, BorderLayout.WEST);
        mainPanel.add(pagePanel, BorderLayout.CENTER);

        frame.revalidate();
        frame.repaint();
    }

    // EFFECTS: Makes a panel that displays the image of stamps, generic if image
    // cannot be found. returns it.
    public JPanel makeStampPagePanel(Page p) {
        List<Stamp> stamps = p.getStamps();
        JPanel pagePanel = new JPanel();

        pagePanel.removeAll();
        pagePanel.setLayout(new GridLayout(0, 5, 10, 10)); // rows cols and idk what the other ones are

        for (Stamp s : stamps) {
            JLabel stampLabel = new JLabel();
            String scottNumber = String.valueOf(s.getScott());
            String imagePath = "./images/" + scottNumber + ".png";

            ImageIcon stampIcon;
            if (new File(imagePath).exists()) {
                stampIcon = new ImageIcon(imagePath);
            } else {
                stampIcon = new ImageIcon("./images/default_stamp.png");
            }

            Image image = stampIcon.getImage().getScaledInstance(100, 100, Image.SCALE_SMOOTH);

            stampLabel.removeAll();
            stampLabel.setHorizontalTextPosition(JLabel.CENTER);
            stampLabel.setVerticalTextPosition(JLabel.BOTTOM);

            stampLabel.setIcon(new ImageIcon(image));
            stampLabel.setText("#" + scottNumber);

            pagePanel.add(stampLabel);
        }

        return pagePanel;
    }

    // EFFECTS: Makes a back button to the pages of a selected book and returns it
    public JButton makeBackButtonToPages(StampBook book) {
        JButton backButton3 = new JButton("Back");
        backButton3.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                openPages(book);
            }
        });

        return backButton3;
    }

    // EFFECTS: This is the main method to run a new StampGUI instance
    public static void main(String[] args) {
        new StampsGUI();
    }
}