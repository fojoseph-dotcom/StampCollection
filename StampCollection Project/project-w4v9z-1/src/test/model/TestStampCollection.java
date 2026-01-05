package model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

// tests for entire collection
class TestStampCollection {

    private StampCollection testStampCollection;
    private StampBook testStampBook;
    private StampBook testStampBook2;

    @BeforeEach
    void runBefore() {
        testStampCollection = new StampCollection();
        testStampBook = new StampBook();
    }

    @Test
    void testConstructor() {
        assertEquals("unnamed", testStampCollection.getCollectionName());
        assertEquals(0, testStampCollection.getBooks().size());

    }

    @Test
    void testAddStampBook() {
        testStampCollection.addStampBook(testStampBook);
        assertEquals(1, testStampCollection.getBooks().size());
    }

    @Test
    void testAddStampBook2() {
        testStampCollection.addStampBook(testStampBook);
        testStampCollection.addStampBook(testStampBook2);
        assertEquals(2, testStampCollection.getBooks().size());
    }

    @Test
    void testSetName() {
        testStampCollection.setCollectionName("Joseph's Collection");
        assertEquals("Joseph's Collection", testStampCollection.getCollectionName());
    }
}
