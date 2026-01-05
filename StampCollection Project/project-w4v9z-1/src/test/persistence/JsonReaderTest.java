package persistence;

import model.StampBook;
import model.StampCollection;

import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

// Credit of code to the JsonSerializationDemo project provided by CPSC 210 UBCV

public class JsonReaderTest extends JsonTest {

    @Test
    void testReaderNonExistentFile() {
        JsonReader reader = new JsonReader("./data/noSuchFile.json");
        try {
            StampCollection sc = reader.read();
            fail("IOException expected");
        } catch (IOException e) {
            // pass
        } 
    }

    @Test
    void testReaderEmptyStampCollection() {
        JsonReader reader = new JsonReader("./data/testReaderEmptyStampCollection.json");
        try {
            StampCollection sc = reader.read();
            assertEquals("", sc.getCollectionName());
            assertEquals(0, sc.getBooks().size());
        } catch (IOException e) {
            fail("Couldn't read from file");
        }
    }

    @Test
    void testReaderGeneralStampCollection() {
        JsonReader reader = new JsonReader("./data/testReaderGeneralStampCollection.json");
        try {
            StampCollection sc = reader.read();
            assertEquals("Collection1", sc.getCollectionName());
            List<StampBook> books = sc.getBooks();
            assertEquals(2, books.size());
            checkStampBook("Blue", books.get(0));
            checkStampBook("Red", books.get(1));
        } catch (IOException e) {
            fail("Couldn't read from file");
        }
    }

    @Test
    void testReaderGeneralStampCollection2() {
        JsonReader reader = new JsonReader("./data/testReaderGeneralStampCollection.json");
        try {
            StampCollection sc = reader.read();
            assertEquals("Collection1", sc.getCollectionName());
            List<StampBook> books = sc.getBooks();
            assertEquals(2, books.size());
            checkStampBookPages(2, books.get(0));
            checkStampBookPages(2, books.get(1));
        } catch (IOException e) {
            fail("Couldn't read from file");
        }
    }

    @Test
    void testReaderGeneralStampCollection3() {
        JsonReader reader = new JsonReader("./data/testReaderGeneralStampCollection.json");
        try {
            StampCollection sc = reader.read();
            assertEquals("Collection1", sc.getCollectionName());
            List<StampBook> books = sc.getBooks();
            assertEquals(2, books.size());
            checkPageStamps(2, books.get(0).getPages().get(0));
            checkPageStamps(2, books.get(1).getPages().get(0));
        } catch (IOException e) {
            fail("Couldn't read from file");
        }
    }

    @Test
    void testReaderGeneralStampCollection4() {
        JsonReader reader = new JsonReader("./data/testReaderGeneralStampCollection.json");
        try {
            StampCollection sc = reader.read();
            List<StampBook> books = sc.getBooks();
            StampBook book1 = books.get(0);
            StampBook book2 = books.get(1);
            assertEquals("uncompleted", book1.getStatus());
            assertEquals("Nah", book2.getPageByNumber(1).getStamps().get(0).getDescription());
            assertEquals(100, book2.getPageByNumber(1).getStamps().get(0).getScott());
        } catch (IOException e) {
            fail("Couldn't read from file");
        }
    }

}
