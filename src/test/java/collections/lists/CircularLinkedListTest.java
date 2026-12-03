package collections.lists;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Iterator;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class CircularLinkedListTest {

    private CircularLinkedList<Integer> list;

    @BeforeEach
    void setUp() {
        list = new CircularLinkedList<>();
    }

    // =========================
    // TEST SIZE
    // =========================

    @Test
    void testSizeEmptyList() {
        assertEquals(0, list.size());
    }

    @Test
    void testSizeAfterAddingElements() {
        list.add(10);
        list.add(20);
        list.add(30);

        assertEquals(3, list.size());
    }

    @Test
    void testSizeAfterRemovingElement() {
        list.add(10);
        list.add(20);
        list.add(30);

        list.remove(Integer.valueOf(20));

        assertEquals(2, list.size());
    }

    // =========================
    // TEST ISEMPTY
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

    @Test
    void testIsEmptyAfterClear() {
        list.add(10);
        list.add(20);

        list.clear();

        assertTrue(list.isEmpty());
    }

    // =========================
    // TEST ADD
    // =========================

    @Test
    void testAddFirstElement() {
        assertTrue(list.add(10));

        assertEquals(1, list.size());
        assertFalse(list.isEmpty());
    }

    @Test
    void testAddMultipleElements() {
        list.add(10);
        list.add(20);
        list.add(30);

        assertEquals(3, list.size());
    }

    @Test
    void testAddNull() {
        assertThrows(NullPointerException.class,
                () -> list.add(null));
    }

    // =========================
    // TEST CONTAINS
    // =========================

    @Test
    void testContainsExistingElement() {
        list.add(10);
        list.add(20);

        assertTrue(list.contains(20));
    }

    @Test
    void testContainsNonExistingElement() {
        list.add(10);
        list.add(20);

        assertFalse(list.contains(30));
    }

    @Test
    void testContainsOnEmptyList() {
        assertFalse(list.contains(10));
    }

    // =========================
    // TEST REMOVE
    // =========================

    @Test
    void testRemoveExistingElement() {
        list.add(10);
        list.add(20);
        list.add(30);

        assertTrue(list.remove(Integer.valueOf(20)));
        assertEquals(2, list.size());
        assertFalse(list.contains(20));
    }

    @Test
    void testRemoveNonExistingElement() {
        list.add(10);
        list.add(20);

        assertFalse(list.remove(Integer.valueOf(30)));
        assertEquals(2, list.size());
    }

    @Test
    void testRemoveFirstElement() {
        list.add(10);
        list.add(20);
        list.add(30);

        assertTrue(list.remove(Integer.valueOf(10)));

        assertFalse(list.contains(10));
        assertEquals(2, list.size());
    }

    @Test
    void testRemoveLastElement() {
        list.add(10);
        list.add(20);
        list.add(30);

        assertTrue(list.remove(Integer.valueOf(30)));

        assertFalse(list.contains(30));
        assertEquals(2, list.size());
    }

    @Test
    void testRemoveOnlyElement() {
        list.add(10);

        assertTrue(list.remove(Integer.valueOf(10)));

        assertTrue(list.isEmpty());
        assertEquals(0, list.size());
    }

    // =========================
    // TEST CLEAR
    // =========================

    @Test
    void testClear() {
        list.add(10);
        list.add(20);
        list.add(30);

        list.clear();

        assertEquals(0, list.size());
        assertTrue(list.isEmpty());
    }

    @Test
    void testClearEmptyList() {
        assertDoesNotThrow(() -> list.clear());

        assertTrue(list.isEmpty());
    }

    // =========================
    // TEST GET
    // =========================

    @Test
    void testGetFirstElement() {
        list.add(10);
        list.add(20);
        list.add(30);

        assertEquals(10, list.get(0));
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

    // =========================
    // TEST ITERATOR
    // =========================

    @Test
    void testIteratorHasNext() {
        Iterator<Integer> iterator = list.iterator();

        assertTrue(iterator.hasNext());
    }

    @Test
    void testIteratorOnEmptyList() {
        Iterator<Integer> iterator = list.iterator();

        assertTrue(iterator.hasNext());

        assertThrows(java.util.NoSuchElementException.class,
                () -> iterator.next());
    }

    @Test
    void testIteratorReturnsElementsInOrder() {
        list.add(10);
        list.add(20);
        list.add(30);

        Iterator<Integer> iterator = list.iterator();

        assertEquals(10, iterator.next());
        assertEquals(20, iterator.next());
        assertEquals(30, iterator.next());
    }

    @Test
    void testIteratorIsCircular() {
        list.add(10);
        list.add(20);
        list.add(30);

        Iterator<Integer> iterator = list.iterator();

        assertEquals(10, iterator.next());
        assertEquals(20, iterator.next());
        assertEquals(30, iterator.next());

        // Dopo l'ultimo elemento riparte dal primo
        assertEquals(10, iterator.next());
        assertEquals(20, iterator.next());
    }

    @Test
    void testIteratorAlwaysHasNext() {
        list.add(10);

        Iterator<Integer> iterator = list.iterator();

        for (int i = 0; i < 100; i++) {
            assertTrue(iterator.hasNext());
            iterator.next();
        }
    }

    // =========================
    // TEST UNSUPPORTED OPERATIONS
    // =========================

    @Test
    void testToArrayUnsupported() {
        assertThrows(UnsupportedOperationException.class,
                () -> list.toArray());
    }

    @Test
    void testContainsAllUnsupported() {
        assertThrows(UnsupportedOperationException.class,
                () -> list.containsAll(java.util.List.of(10)));
    }

    @Test
    void testAddAllUnsupported() {
        assertThrows(UnsupportedOperationException.class,
                () -> list.addAll(java.util.List.of(10)));
    }

    @Test
    void testRemoveAllUnsupported() {
        assertThrows(UnsupportedOperationException.class,
                () -> list.removeAll(java.util.List.of(10)));
    }

    @Test
    void testRetainAllUnsupported() {
        assertThrows(UnsupportedOperationException.class,
                () -> list.retainAll(java.util.List.of(10)));
    }

    @Test
    void testSetUnsupported() {
        assertThrows(UnsupportedOperationException.class,
                () -> list.set(0, 10));
    }

    @Test
    void testAddIndexUnsupported() {
        assertThrows(UnsupportedOperationException.class,
                () -> list.add(0, 10));
    }

    @Test
    void testRemoveIndexUnsupported() {
        assertThrows(UnsupportedOperationException.class,
                () -> list.remove(0));
    }

    @Test
    void testIndexOfUnsupported() {
        assertThrows(UnsupportedOperationException.class,
                () -> list.indexOf(10));
    }

    @Test
    void testLastIndexOfUnsupported() {
        assertThrows(UnsupportedOperationException.class,
                () -> list.lastIndexOf(10));
    }

    @Test
    void testListIteratorUnsupported() {
        assertThrows(UnsupportedOperationException.class,
                () -> list.listIterator());
    }

    @Test
    void testSubListUnsupported() {
        assertThrows(UnsupportedOperationException.class,
                () -> list.subList(0, 1));
    }
}