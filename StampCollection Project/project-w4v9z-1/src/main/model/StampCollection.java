package model;

import java.util.ArrayList;
import java.util.List;

import org.json.JSONArray;
import org.json.JSONObject;
import persistence.Writable;

// represents the entire collection
public class StampCollection implements Writable {

    private String collectionName;
    private List<StampBook> stampBooks;

    // EFFECTS constructs a new StampCollection
    public StampCollection() {

        this.collectionName = "unnamed";
        this.stampBooks = new ArrayList<StampBook>();
    }
    // MODIFIES: this
    // EFFECTS: returns the collection name

    public StampCollection setCollectionName(String sc) {
        this.collectionName = sc;
        return this;
    }

    // EFFECTS returns the collection name

    public String getCollectionName() {
        return this.collectionName;
    }

    // MODIFIES: this
    // EFFECTS: adds a stamp book to a collection

    public StampCollection addStampBook(StampBook n) {
        stampBooks.add(n);
        return this;
    }

    // EFFECTS: returns the list of books in a collection

    public List<StampBook> getBooks() {
        return this.stampBooks;
    }

    // Credit of code to the JsonSerializationDemo project provided by CPSC 210 UBCV

    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("name", collectionName);
        json.put("books", booksToJson());
        return json;
    }

    private JSONArray booksToJson() {
        JSONArray jsonArray = new JSONArray();
        for (StampBook book : getBooks()) {
            jsonArray.put(book.toJson());
        }
        return jsonArray;
    }

}
