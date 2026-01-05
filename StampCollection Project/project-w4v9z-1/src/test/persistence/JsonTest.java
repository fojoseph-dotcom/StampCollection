package persistence;

import model.Page;
import model.StampBook;

import static org.junit.jupiter.api.Assertions.assertEquals;

// Credit of code to the JsonSerializationDemo project provided by CPSC 210 UBCV

public class JsonTest {
    protected void checkStampBook(String expectedName, StampBook stampBook) {
        assertEquals(expectedName, stampBook.getBookName());
    }

    protected void checkStampBookPages(Integer expectedPages, StampBook stampBook) {
        assertEquals(expectedPages, stampBook.getPages().size());
    }

    protected void checkPageStamps(Integer expectedStamps, Page page) {
        assertEquals(expectedStamps, page.getStamps().size());
    }
}
