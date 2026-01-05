package persistence;

import model.Page;
import model.Stamp;
import model.StampBook;
import model.StampCollection;

import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

// Credit of code to the JsonSerializationDemo project provided by CPSC 210 UBCV

public class JsonWriterTest extends JsonTest {

    @Test
    void testWriterInvalidFile() {
        try {
            StampCollection sc = new StampCollection();
            JsonWriter writer = new JsonWriter("./data/my\0illegal:fileName.json");
            writer.open();
            fail("IOException was expected");
        } catch (IOException e) {
            // pass
        }
    }
    
    @Test
    void testWriterEmptyStampCollection() {
        try {
            StampCollection sc = new StampCollection();
            sc.setCollectionName("Collection1");
            JsonWriter writer = new JsonWriter("./data/testWriterEmptyStampCollection.json");
            writer.open();
            writer.write(sc);
            writer.close();

            JsonReader reader = new JsonReader("./data/testWriterEmptyStampCollection.json");
            sc = reader.read();
            assertEquals("Collection1", sc.getCollectionName());
            assertEquals(0, sc.getBooks().size());
        } catch (IOException e) {
            fail("Exception should not have been thrown");
        }
    }

    @Test
    void testWriterGeneralStampCollection() {
        try {
            StampCollection sc = new StampCollection();
            sc.setCollectionName("Collection1");

            StampBook sc1 = new StampBook();
            StampBook sc2 = new StampBook();

            sc1.setBookName("Blue");
            sc2.setBookName("Red");

            sc.addStampBook(sc1);
            sc.addStampBook(sc2);
            JsonWriter writer = new JsonWriter("./data/testWriterGeneralStampCollection.json");
            writer.open();
            writer.write(sc);
            writer.close();

            JsonReader reader = new JsonReader("./data/testWriterGeneralStampCollection.json");
            sc = reader.read();
            assertEquals("Collection1", sc.getCollectionName());
            List<StampBook> books = sc.getBooks();
            assertEquals(2, books.size());
            checkStampBook("Blue", books.get(0));
            checkStampBook("Red", books.get(1));

        } catch (IOException e) {
            fail("Exception should not have been thrown");
        }
    }

    @Test
    void testWriterGeneralStampCollection2() {
        try {
            StampCollection sc = new StampCollection();
            sc.setCollectionName("Collection1");

            StampBook sc1 = new StampBook();
            StampBook sc2 = new StampBook();

            Stamp stamp1 = new Stamp();
            stamp1.assignScott(100);
            stamp1.describe("nah");

            sc1.setBookName("Blue");
            sc2.setBookName("Red");

            sc2.addPagesToBook(50);

            sc2.getPageByNumber(1).addStamp(stamp1);

            sc.addStampBook(sc1);
            sc.addStampBook(sc2);
            JsonWriter writer = new JsonWriter("./data/testWriterGeneralStampCollection.json");
            writer.open();
            writer.write(sc);
            writer.close();

            JsonReader reader = new JsonReader("./data/testWriterGeneralStampCollection.json");
            sc = reader.read();
        } catch (IOException e) {
            fail("Exception should not have been thrown");
        }
    }

    @Test
    void testWriterGeneralStampCollection3() {
        try {
            StampCollection sc = new StampCollection();
            sc.setCollectionName("Collection3");

            StampBook sc1 = new StampBook();
            sc1.setBookName("Blue");
            sc.addStampBook(sc1);

            Page pg1 = new Page();
            Stamp stamp3 = new Stamp();
            pg1.addStamp(stamp3);

            Stamp stamp2 = new Stamp();
            stamp2.assignBook(sc1);
            stamp2.assignPages(pg1);

            JsonWriter writer = new JsonWriter("./data/testWriterGeneralStampCollection3.json");
            writer.open();
            writer.write(sc);
            writer.close();

            JsonReader reader = new JsonReader("./data/testWriterGeneralStampCollection3.json");
            sc = reader.read();

        } catch (IOException e) {
            fail("Exception should not have been thrown");
        }
    }

}
