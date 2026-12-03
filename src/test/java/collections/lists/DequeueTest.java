
package collections.lists;

import static org.junit.jupiter.api.Assertions.*;

import java.util.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class DequeueTest {

    private Dequeue<Integer> deque;

    @BeforeEach
    void setUp() {
        deque = new Dequeue<>();
    }

    // SIZE E ISEMPTY

    @Test
    void testInitiallyEmpty() {
        assertTrue(deque.isEmpty());
        assertEquals(0, deque.size());
    }

    @Test
    void testSizeAfterAddingElements() {
        deque.addFirst(10);
        deque.addLast(20);
        deque.addLast(30);

        assertEquals(3, deque.size());
        assertFalse(deque.isEmpty());
    }

    // ADDFIRST / ADDLAST

    @Test
    void testAddFirstAndLast() {
        deque.addFirst(20);
        deque.addFirst(10);
        deque.addLast(30);
        deque.addLast(40);

        assertEquals(10, deque.getFirst());
        assertEquals(40, deque.getLast());
        assertEquals(4, deque.size());
    }

    @Test
    void testAddNull() {
        assertThrows(NullPointerException.class,
                () -> deque.addFirst(null));

        assertThrows(NullPointerException.class,
                () -> deque.addLast(null));
    }

    // OFFER

    @Test
    void testOfferFirstAndLast() {
        assertTrue(deque.offerFirst(10));
        assertTrue(deque.offerLast(20));

        assertEquals(10, deque.peekFirst());
        assertEquals(20, deque.peekLast());
    }

    // REMOVEFIRST / REMOVELAST

    @Test
    void testRemoveFirstAndLast() {
        deque.add(10);
        deque.add(20);
        deque.add(30);

        assertEquals(10, deque.removeFirst());
        assertEquals(30, deque.removeLast());

        assertEquals(1, deque.size());
        assertEquals(20, deque.getFirst());
    }

    @Test
    void testRemoveFromEmptyDeque() {
        assertThrows(NoSuchElementException.class,
                () -> deque.removeFirst());

        assertThrows(NoSuchElementException.class,
                () -> deque.removeLast());
    }

    @Test
    void testRemoveOnlyElement() {
        deque.add(10);

        assertEquals(10, deque.removeFirst());
        assertTrue(deque.isEmpty());
    }

    // POLLFIRST / POLLLAST

    @Test
    void testPollFirstAndLast() {
        deque.add(10);
        deque.add(20);
        deque.add(30);

        assertEquals(10, deque.pollFirst());
        assertEquals(30, deque.pollLast());

        assertEquals(20, deque.peek());
    }

    @Test
    void testPollEmptyDeque() {
        assertNull(deque.pollFirst());
        assertNull(deque.pollLast());
        assertNull(deque.poll());
    }

    // GET / PEEK

    @Test
    void testGetFirstAndLast() {
        deque.add(10);
        deque.add(20);

        assertEquals(10, deque.getFirst());
        assertEquals(20, deque.getLast());
    }

    @Test
    void testGetFromEmptyDeque() {
        assertThrows(NoSuchElementException.class,
                () -> deque.getFirst());

        assertThrows(NoSuchElementException.class,
                () -> deque.getLast());
    }

    @Test
    void testPeekFirstAndLast() {
        deque.add(10);
        deque.add(20);

        assertEquals(10, deque.peekFirst());
        assertEquals(20, deque.peekLast());

        assertEquals(2, deque.size());
    }

    @Test
    void testPeekEmptyDeque() {
        assertNull(deque.peekFirst());
        assertNull(deque.peekLast());
    }

    // REMOVE OCCURRENCES

    @Test
    void testRemoveFirstOccurrence() {
        deque.add(10);
        deque.add(20);
        deque.add(10);
        deque.add(30);

        assertTrue(deque.removeFirstOccurrence(10));

        assertEquals(3, deque.size());
        assertEquals(20, deque.getFirst());
    }

    @Test
    void testRemoveLastOccurrence() {
        deque.add(10);
        deque.add(20);
        deque.add(10);
        deque.add(30);

        assertTrue(deque.removeLastOccurrence(10));

        assertEquals(3, deque.size());
        assertEquals(10, deque.getFirst());
        assertEquals(30, deque.getLast());
    }

    @Test
    void testRemoveOccurrenceNotPresent() {
        deque.add(10);
        deque.add(20);

        assertFalse(deque.removeFirstOccurrence(30));
        assertFalse(deque.removeLastOccurrence(30));
    }

    // QUEUE METHODS

    @Test
    void testQueueOperations() {
        deque.add(10);
        deque.add(20);

        assertEquals(10, deque.element());
        assertEquals(10, deque.peek());

        assertEquals(10, deque.remove());
        assertEquals(20, deque.poll());
    }

    @Test
    void testElementOnEmptyDeque() {
        assertThrows(NoSuchElementException.class,
                () -> deque.element());

        assertThrows(NoSuchElementException.class,
                () -> deque.remove());
    }

    // STACK METHODS

    @Test
    void testPushAndPop() {
        deque.push(10);
        deque.push(20);

        assertEquals(20, deque.pop());
        assertEquals(10, deque.pop());

        assertTrue(deque.isEmpty());
    }

    @Test
    void testPopEmptyDeque() {
        assertThrows(NoSuchElementException.class,
                () -> deque.pop());
    }

    // REMOVE / CONTAINS

    @Test
    void testRemoveSpecificElement() {
        deque.add(10);
        deque.add(20);
        deque.add(30);

        assertTrue(deque.remove(Integer.valueOf(20)));

        assertFalse(deque.contains(20));
        assertEquals(2, deque.size());
    }

    @Test
    void testRemoveNotPresent() {
        deque.add(10);

        assertFalse(deque.remove(Integer.valueOf(20)));
    }

    @Test
    void testContains() {
        deque.add(10);
        deque.add(20);

        assertTrue(deque.contains(10));
        assertFalse(deque.contains(30));
    }

    // ITERATOR

    @Test
    void testIterator() {
        deque.add(10);
        deque.add(20);
        deque.add(30);

        Iterator<Integer> iterator = deque.iterator();

        assertEquals(10, iterator.next());
        assertEquals(20, iterator.next());
        assertEquals(30, iterator.next());

        assertFalse(iterator.hasNext());
    }

    @Test
    void testDescendingIterator() {
        deque.add(10);
        deque.add(20);
        deque.add(30);

        Iterator<Integer> iterator = deque.descendingIterator();

        assertEquals(30, iterator.next());
        assertEquals(20, iterator.next());
        assertEquals(10, iterator.next());

        assertFalse(iterator.hasNext());
    }

    @Test
    void testIteratorEmptyDeque() {
        Iterator<Integer> iterator = deque.iterator();

        assertFalse(iterator.hasNext());

        assertThrows(NoSuchElementException.class,
                () -> iterator.next());
    }

    @Test
    void testIteratorFailFastAfterAdd() {
        deque.add(10);
        deque.add(20);

        Iterator<Integer> iterator = deque.iterator();

        assertEquals(10, iterator.next());

        deque.add(30);

        assertThrows(IllegalStateException.class,
                () -> iterator.next());
    }

    @Test
    void testIteratorFailFastAfterRemove() {
        deque.add(10);
        deque.add(20);

        Iterator<Integer> iterator = deque.iterator();

        deque.removeFirst();

        assertThrows(IllegalStateException.class,
                () -> iterator.next());
    }

    // COLLECTION METHODS

    @Test
    void testContainsAll() {
        deque.add(10);
        deque.add(20);
        deque.add(30);

        assertTrue(deque.containsAll(List.of(10, 20)));
        assertFalse(deque.containsAll(List.of(10, 40)));
    }

    @Test
    void testAddAll() {
        assertTrue(deque.addAll(List.of(10, 20, 30)));

        assertEquals(3, deque.size());
        assertEquals(10, deque.getFirst());
        assertEquals(30, deque.getLast());
    }

    @Test
    void testRemoveAll() {
        deque.add(10);
        deque.add(20);
        deque.add(30);

        assertTrue(deque.removeAll(List.of(10, 30)));

        assertEquals(1, deque.size());
        assertEquals(20, deque.getFirst());
    }

    @Test
    void testRetainAll() {
        deque.add(10);
        deque.add(20);
        deque.add(30);

        assertTrue(deque.retainAll(List.of(10, 30)));

        assertEquals(2, deque.size());
        assertTrue(deque.contains(10));
        assertTrue(deque.contains(30));
        assertFalse(deque.contains(20));
    }

    // CLEAR

    @Test
    void testClear() {
        deque.add(10);
        deque.add(20);
        deque.add(30);

        deque.clear();

        assertTrue(deque.isEmpty());
        assertEquals(0, deque.size());
    }

    // TOARRAY

    @Test
    void testToArrayUnsupported() {
        assertThrows(UnsupportedOperationException.class,
                () -> deque.toArray());

        assertThrows(UnsupportedOperationException.class,
                () -> deque.toArray(new Integer[0]));
    }
}
