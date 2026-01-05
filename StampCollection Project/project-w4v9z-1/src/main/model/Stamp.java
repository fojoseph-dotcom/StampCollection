package model;

import java.util.ArrayList;
import java.util.List;

import org.json.JSONArray;
import org.json.JSONObject;
import persistence.Writable;

// represents an individual stamp
public class Stamp implements Writable {

    private double scott;
    private List<Page> pages;
    private List<StampBook> books;
    private String description;

    // EFFECTS constructs a new Stamp
    public Stamp() {

        this.scott = 0;
        this.pages = new ArrayList<Page>();
        this.books = new ArrayList<StampBook>();
        this.description = "";

    }

    // MODIFIES: the scott number of a stamp
    // EFFECTS: returns the new stamp

    public Stamp assignScott(double n) {
        this.scott = n;
        return this;
    }

    // EFFECTS: returns scott number

    public Double getScott() {
        return this.scott;
    }

    // REQUIRES: that you assign > 0 pages.
    // MODIFIES: this
    // EFFECTS: you are adding pages to a stamp

    public Stamp assignPages(Page p) {
        this.pages.add(p);
        return this;
    }

    // EFFECTS: returns the list of pages of a Stamp

    public List<Page> getPages() {
        return this.pages;
    }

    // MODIFIES: this
    // EFFECTS: adds a book to a stamp

    public Stamp assignBook(StampBook b) {
        this.books.add(b);
        return this;
    }

    // EFFECTS: returns stamp's list of books

    public List<StampBook> getBooks() {
        return this.books;
    }

    // MODIFIES: the description of a stamp
    // EFFECTS: this

    public Stamp describe(String d) {
        this.description = d;
        return this; // STUB
    }

    // EFFECTS: this

    public String getDescription() {
        return this.description;
    }

    // Credit of code to the JsonSerializationDemo project provided by CPSC 210 UBCV

    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("scott", scott);
        json.put("pages", pagesToJson());
        json.put("books", booksToJson());
        json.put("description", description);
        return json;
    }

    // EFFECTS: returns pages in this stamp as a JSON array
    private JSONArray pagesToJson() {
        JSONArray jsonArray = new JSONArray();

        // for (Page p : pages) {
        // jsonArray.put(p.toJson());
        // }

        return jsonArray;
    }

    // EFFECTS: returns books in this stamp as a JSON array
    private JSONArray booksToJson() {
        JSONArray jsonArray = new JSONArray();

        // for (StampBook b : books) {
        // jsonArray.put(b.toJson());
        // }

        return jsonArray;
    }
}
