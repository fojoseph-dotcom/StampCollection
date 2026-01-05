package model;

import java.util.ArrayList;
import java.util.List;

import org.json.JSONArray;
import org.json.JSONObject;
import persistence.Writable;

// represents a stamp book
public class StampBook implements Writable {

    private String status;
    private List<Page> pages;
    private String name;

    // EFFECTS constructs a new StampBook
    public StampBook() {

        this.name = "unnamed";
        this.status = "uncompleted";
        this.pages = new ArrayList<Page>();

    }

    // MODIFIES: this
    // EFFECTS: sets a new book name

    public StampBook setBookName(String n) {
        this.name = n;
        return this;
    }

    // EFFECTS: returns the book's name

    public String getBookName() {
        return this.name;
    }

    // MODIFIES: this
    // EFFECTS: changes the status of the book

    public StampBook setStatus(String s) {
        this.status = s;
        return this;
    }

    // EFFECTS: returns status

    public String getStatus() {
        return this.status;
    }

    // REQUIRES: you add more than 0 pages.
    // MODIFIES: this
    // EFFECTS: returns the new stampbook with pages added

    public StampBook addPagesToBook(int num) {
        for (int i = 0; i < num; i++) {
            Page newPage = new Page();
            pages.add(newPage);
        }
        return this;
    }

    // EFFECTS: returns list of pages of a book

    public List<Page> getPages() {
        return this.pages;
    }

    // REQUIRES: pageNum > 0

    // EFFECTS: returns the page when given a page number of a book.
    public Page getPageByNumber(int pageNum) {
        return pages.get(pageNum - 1);
    }

    // MODIFIES: this
    // EFFECTS: adds a page to this stamp book
    public void addPage(Page page) {
        pages.add(page);
    }

    // Credit of code to the JsonSerializationDemo project provided by CPSC 210 UBCV

    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("bookName", name);
        json.put("status", status);
        json.put("pages", pagesToJson());
        // json.put("stampbooks", booksToJson());
        return json;
    }

    // EFFECTS: returns pages in this stamp book as a JSON array
    private JSONArray pagesToJson() {
        JSONArray jsonArray = new JSONArray();
        for (Page page : pages) {
            jsonArray.put(page.toJson());
        }
        return jsonArray;
    }

}