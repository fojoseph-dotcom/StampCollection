package model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

// tests for pages
public class TestPage {

    private Page testPage;
    private StampBook testStampBook;
    private Stamp testStamp;

    @BeforeEach
    void runBefore() {
        testPage = new Page();
        testStampBook = new StampBook();
        testStamp = new Stamp();
    }

    @Test
    void testConstructor() {
        assertEquals(testStampBook.getClass(), testPage.getBook().getClass());
        assertEquals(0, testPage.getStamps().size());
    }

    @Test
    void testBook() {
        assertEquals(testStampBook, testPage.setBook(testStampBook).getBook());
    }

    @Test
    void testStamp() {
        assertEquals(1, testPage.addStamp(testStamp).getStamps().size());
    }

}
