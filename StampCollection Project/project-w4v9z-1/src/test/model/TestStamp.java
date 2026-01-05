package model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.List;

// tests for stamps
public class TestStamp {

    private Stamp testStamp;
    private Page testPage;
    private Page testPage2;
    private StampBook testStampBook;
    private List<StampBook> testListStampBook;

    @BeforeEach
    void runBefore() {
        testStamp = new Stamp();
        testStampBook = new StampBook();
        testListStampBook = new ArrayList<StampBook>();
        testPage = new Page();
        testPage2 = new Page();
    }

    @Test
    void testConstructor() {
        assertEquals(0, testStamp.getScott());
        assertEquals(0, testStamp.getPages().size());
        assertEquals(testListStampBook.getClass(), testStamp.getBooks().getClass());
        assertEquals("", testStamp.getDescription());
    }

    @Test
    void testScott() {
        assertEquals(327, testStamp.assignScott(327).getScott());
    }

    @Test
    void testPage() {
        assertEquals(testPage, testStamp.assignPages(testPage).getPages().get(0));
        assertEquals(2, testStamp.assignPages(testPage2).getPages().size());
    }

    @Test
    void testBook() {
        assertEquals(testStampBook, testStamp.assignBook(testStampBook).getBooks().get(0));
    }

    @Test
    void testDescrip() {
        assertEquals("Testing", testStamp.describe("Testing").getDescription());
    }

}
