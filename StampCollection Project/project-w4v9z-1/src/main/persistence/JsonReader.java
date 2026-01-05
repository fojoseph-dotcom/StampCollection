package persistence;

import model.StampCollection;
import model.StampBook;
import model.Page;
import model.Stamp;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.stream.Stream;

import org.json.*;

// Credit of code to the JsonSerializationDemo project provided by CPSC 210 UBCV

// Represents a reader that reads stamp collection from JSON data stored in file

public class JsonReader {

    private String source;

    // EFFECTS: constructs reader to read from source file
    public JsonReader(String source) {
        this.source = source;
    }

    // EFFECTS: reads stamp collection from file and returns it;
    // throws IOException if an error occurs reading data from file
    public StampCollection read() throws IOException {
        String jsonData = readFile(source);
        JSONObject jsonObject = new JSONObject(jsonData);
        return parseStampCollection(jsonObject);
    }

    // EFFECTS: reads source file as string and returns it
    private String readFile(String source) throws IOException {
        StringBuilder contentBuilder = new StringBuilder();

        try (Stream<String> stream = Files.lines(Paths.get(source), StandardCharsets.UTF_8)) {
            stream.forEach(s -> contentBuilder.append(s));
        }

        return contentBuilder.toString();
    }

    // EFFECTS: parses stamp collection from JSON object and returns it
    private StampCollection parseStampCollection(JSONObject jsonObject) {
        String name = jsonObject.getString("name");
        StampCollection sc = new StampCollection();
        sc.setCollectionName(name);
        addStampBooks(sc, jsonObject);
        return sc;
    }

    // MODIFIES: sc
    // EFFECTS: parses stamp books from JSON object and adds them to StampCollection
    private void addStampBooks(StampCollection sc, JSONObject jsonObject) {
        JSONArray jsonArray = jsonObject.getJSONArray("books");
        for (Object json : jsonArray) {
            JSONObject nextBook = (JSONObject) json;
            addStampBook(sc, nextBook);
        }
    }

    // MODIFIES: sc
    // EFFECTS: parses a stamp book from JSON object and adds it to StampCollection
    private void addStampBook(StampCollection sc, JSONObject jsonObject) {
        String name = jsonObject.getString("bookName");
        StampBook sc2 = new StampBook();
        sc2.setBookName(name);
        addPages(sc2, jsonObject);
        sc.addStampBook(sc2);
    }

    // MODIFIES: book
    // EFFECTS: parses pages from JSON object and adds them to the StampBook
    private void addPages(StampBook book, JSONObject jsonObject) {
        JSONArray jsonArray = jsonObject.getJSONArray("pages");
        for (Object json : jsonArray) {
            JSONObject nextPage = (JSONObject) json;
            addPage(book, nextPage);
        }
    }

    // MODIFIES: book
    // EFFECTS: parses a page from JSON object and adds it to StampBook
    private void addPage(StampBook book, JSONObject jsonObject) {
        Page page = new Page();
        addStamps(page, jsonObject);
        book.addPage(page);
    }

    // MODIFIES: page
    // EFFECTS: parses stamps from JSON object and adds them to Page
    private void addStamps(Page page, JSONObject jsonObject) {
        JSONArray jsonArray = jsonObject.getJSONArray("stamps");
        for (Object json : jsonArray) {
            JSONObject nextStamp = (JSONObject) json;
            addStamp(page, nextStamp);
        }
    }

    // MODIFIES: page
    // EFFECTS: parses a stamp from JSON object and adds it to Page
    private void addStamp(Page page, JSONObject jsonObject) {
        double scottNumber = jsonObject.getDouble("scott");
        String description = jsonObject.getString("description");
        Stamp stamp = new Stamp();
        stamp.assignScott(scottNumber).describe(description);
        page.addStamp(stamp);
    }

}
