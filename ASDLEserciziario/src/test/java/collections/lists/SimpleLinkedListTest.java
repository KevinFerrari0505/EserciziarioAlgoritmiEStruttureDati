
package collections.lists;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class SimpleLinkedListTest {

    private SimpleLinkedList<Integer> list;

    @BeforeEach
    void setUp() {
        list = new SimpleLinkedList<>();
    }

    // =========================
    // ADD
    // =========================

    @Test
    void testAdd() {
        assertTrue(list.add(10));
        assertTrue(list.add(20));
        assertTrue(list.add(30));

        assertEquals(3, list.size());
    }

    @Test
    void testAddNull() {
        assertTrue(list.add(null));
        assertEquals(1, list.size());
    }

    @Test
    void testAddDuplicates() {
        list.add(10);
        list.add(20);
        list.add(10);

        assertEquals(3, list.size());
        assertEquals(0, list.indexOf(10));
    }

    // =========================
    // SEARCH
    // =========================

    @Test
    void testSearchExistingElement() {
        list.add(10);
        list.add(20);
        list.add(30);

        assertEquals(20, list.search(20));
    }

    @Test
    void testSearchNonExistingElement() {
        list.add(10);
        list.add(20);

        assertNull(list.search(30));
    }

    @Test
    void testSearchNull() {
        list.add(10);
        list.add(null);
        list.add(30);

        assertNull(list.search(null));
    }

    @Test
    void testSearchOnEmptyList() {
        assertNull(list.search(10));
    }

    // =========================
    // REMOVE
    // =========================

    @Test
    void testRemoveExistingElement() {
        list.add(10);
        list.add(20);
        list.add(30);

        assertTrue(list.remove(20));

        assertEquals(2, list.size());
        assertNull(list.search(20));
    }

    @Test
    void testRemoveFirstElement() {
        list.add(10);
        list.add(20);
        list.add(30);

        assertTrue(list.remove(10));

        assertEquals(2, list.size());
        assertEquals(20, list.get(0));
    }

    @Test
    void testRemoveLastElement() {
        list.add(10);
        list.add(20);
        list.add(30);

        assertTrue(list.remove(30));

        assertEquals(2, list.size());
        assertEquals(20, list.get(1));
    }

    @Test
    void testRemoveNonExistingElement() {
        list.add(10);
        list.add(20);

        assertFalse(list.remove(30));
        assertEquals(2, list.size());
    }

    @Test
    void testRemoveOnlyElement() {
        list.add(10);

        assertTrue(list.remove(10));

        assertTrue(list.isEmpty());
        assertEquals(0, list.size());
    }

    @Test
    void testRemoveNull() {
        list.add(10);
        list.add(null);
        list.add(30);

        assertTrue(list.remove(null));

        assertEquals(2, list.size());
        assertEquals(10, list.get(0));
    }

    @Test
    void testRemoveFirstDuplicate() {
        list.add(10);
        list.add(20);
        list.add(10);

        assertTrue(list.remove(10));

        assertEquals(2, list.size());
        assertEquals(10, list.get(1));
    }

    // =========================
    // SIZE
    // =========================

    @Test
    void testSizeEmptyList() {
        assertEquals(0, list.size());
    }

    @Test
    void testSizeAfterOperations() {
        list.add(10);
        list.add(20);
        list.add(30);

        list.remove(20);

        assertEquals(2, list.size());
    }

    // =========================
    // INDEXOF
    // =========================

    @Test
    void testIndexOfExistingElement() {
        list.add(10);
        list.add(20);
        list.add(30);

        assertEquals(1, list.indexOf(20));
    }

    @Test
    void testIndexOfNonExistingElement() {
        list.add(10);
        list.add(20);

        assertEquals(-1, list.indexOf(30));
    }

    @Test
    void testIndexOfDuplicate() {
        list.add(10);
        list.add(20);
        list.add(10);

        assertEquals(0, list.indexOf(10));
    }

    @Test
    void testIndexOfNull() {
        list.add(10);
        list.add(null);
        list.add(30);

        assertEquals(1, list.indexOf(null));
    }

    @Test
    void testIndexOfOnEmptyList() {
        assertEquals(-1, list.indexOf(10));
    }

    // =========================
    // GET
    // =========================

    @Test
    void testGetElements() {
        list.add(10);
        list.add(20);
        list.add(30);

        assertEquals(10, list.get(0));
        assertEquals(20, list.get(1));
        assertEquals(30, list.get(2));
    }

    @Test
    void testGetNullElement() {
        list.add(10);
        list.add(null);
        list.add(30);

        assertNull(list.get(1));
    }

    @Test
    void testGetNegativeIndex() {
        assertThrows(IndexOutOfBoundsException.class,
                () -> list.get(-1));
    }

    @Test
    void testGetIndexOutOfBounds() {
        list.add(10);
        list.add(20);

        assertThrows(IndexOutOfBoundsException.class,
                () -> list.get(2));
    }

    @Test
    void testGetOnEmptyList() {
        assertThrows(IndexOutOfBoundsException.class,
                () -> list.get(0));
    }

    // =========================
    // ISEMPTY
    // =========================

    @Test
    void testIsEmptyInitially() {
        assertTrue(list.isEmpty());
    }

    @Test
    void testIsEmptyAfterAddingElement() {
        list.add(10);

        assertFalse(list.isEmpty());
    }

    // =========================
    // CLEAR
    // =========================

    @Test
    void testClear() {
        list.add(10);
        list.add(20);
        list.add(30);

        list.clear();

        assertTrue(list.isEmpty());
        assertEquals(0, list.size());
    }

    @Test
    void testClearEmptyList() {
        assertDoesNotThrow(() -> list.clear());

        assertTrue(list.isEmpty());
    }

    // =========================
    // REVERSE
    // =========================

    @Test
    void testReverse() {
        list.add(10);
        list.add(20);
        list.add(30);
        list.add(40);

        list.reverse();

        assertEquals(40, list.get(0));
        assertEquals(30, list.get(1));
        assertEquals(20, list.get(2));
        assertEquals(10, list.get(3));
    }

    @Test
    void testReverseEmptyList() {
        list.reverse();

        assertTrue(list.isEmpty());
        assertEquals(0, list.size());
    }

    @Test
    void testReverseSingleElement() {
        list.add(10);

        list.reverse();

        assertEquals(10, list.get(0));
        assertEquals(1, list.size());
    }

    @Test
    void testReverseTwice() {
        list.add(10);
        list.add(20);
        list.add(30);

        list.reverse();
        list.reverse();

        assertEquals(10, list.get(0));
        assertEquals(20, list.get(1));
        assertEquals(30, list.get(2));
    }

    @Test
    void testReverseWithNullAndDuplicates() {
        list.add(10);
        list.add(null);
        list.add(10);

        list.reverse();

        assertEquals(10, list.get(0));
        assertNull(list.get(1));
        assertEquals(10, list.get(2));
    }

    // =========================
    // INTEGRAZIONE
    // =========================

    @Test
    void testCompleteSequence() {
        list.add(10);
        list.add(20);
        list.add(30);

        list.remove(20);
        list.add(40);
        list.reverse();

        assertEquals(2, list.indexOf(10));
        assertEquals(40, list.get(0));
        assertEquals(2, list.size());

        list.clear();

        assertTrue(list.isEmpty());
    }
}
