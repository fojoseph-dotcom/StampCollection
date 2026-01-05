package model;

import java.util.ArrayList;
import java.util.List;

import org.json.JSONArray;
import org.json.JSONObject;
import persistence.Writable;

// represents a page in a stampbook.
public class Page implements Writable {
    private List<Stamp> stamps;
    private StampBook book;

    // EFFECTS Constructs a new Page
    public Page() {

        this.book = new StampBook();
        this.stamps = new ArrayList<Stamp>();

    }

    // MODIFIES: this
    // EFFECTS: sets a book to a page

    public Page setBook(StampBook sb) {
        this.book = sb;
        return this;
    }

    // EFFECTS: returns book

    public StampBook getBook() {
        return this.book;
    }

    // MODIFIES: this
    // EFFECTS: adds a stamp to list of stamps in a page

    public Page addStamp(Stamp i) {
        this.stamps.add(i);
        return this;
    }

    // EFFECTS: returns list of stamps

    public List<Stamp> getStamps() {
        return this.stamps;
    }

    // Credit of code to the JsonSerializationDemo project provided by CPSC 210 UBCV

    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("book", book);
        json.put("stamps", stampsToJson());
        return json;
    }

    // EFFECTS: returns pages in this book as a JSON array
    private JSONArray stampsToJson() {
        JSONArray jsonArray = new JSONArray();
        for (Stamp s : stamps) {
            jsonArray.put(s.toJson());
        }
        return jsonArray;
    }

}
