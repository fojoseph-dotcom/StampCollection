package model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

// tests for stamp books
class TestStampBook {

    private StampBook testStampBook;

    @BeforeEach
    void runBefore() {
        testStampBook = new StampBook();
    }

    @Test
    void testConstructor() {
        assertEquals("unnamed", testStampBook.getBookName());
        assertEquals("uncompleted", testStampBook.getStatus());
        assertEquals(0, testStampBook.getPages().size());
    }

    @Test
    void testBookName() {
        testStampBook.setBookName("Blue Book #1");
        assertEquals("Blue Book #1", testStampBook.getBookName());
    }

    @Test
    void testStatus() {
        testStampBook.setStatus("uncompleted");
        assertEquals("uncompleted", testStampBook.getStatus());
    }

    @Test
    void testStatus2() {
        testStampBook.setStatus("completed");
        assertEquals("completed", testStampBook.getStatus());
    }

    @Test
    void testPages() {
        testStampBook.addPagesToBook(50);
        assertEquals(50, testStampBook.getPages().size());
    }

    @Test
    void testGetPage() {
        testStampBook.addPagesToBook(50);
        assertEquals(testStampBook.getPages().get(14), testStampBook.getPageByNumber(15));
    }

    @Test
    void testAddPagetoBook() {
        Page testPage = new Page();
        testStampBook.addPage(testPage);
        assertEquals(1, testStampBook.getPages().size());
    }
}
