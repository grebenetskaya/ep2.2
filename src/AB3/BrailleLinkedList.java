package AB3;
import AB3.Interfaces.List;
import AB3.Provided.ListNode;

/**
 * A custom implementation of a singly linked list for storing {@code ListNode} elements.
 * The {@code BrailleLinkedList} class provides methods for adding, removing, and retrieving
 * elements from both the head and tail of the list, as well as methods for inserting and
 * removing elements at specific indices. It also includes methods for clearing the list.
 *
 * <p>This class is particularly designed to operate with {@code ListNode} objects which represent
 * nodes in a linked list, each containing a bitmap and a reference to the next node.</p>
 */
public class BrailleLinkedList implements List {
    private ListNode head;
    private ListNode tail;
    private int size;


    /**
     * Constructor initializes an empty BrailleLinkedList.
     */
    public BrailleLinkedList() {
        head = tail = null;
        this.size = 0;
    }

    /**
     * Returns the number of nodes in the BrailleLinkedList.
     *
     * @return the current size of the list.
     */
    @Override
    public int size() {
        return this.size;
    }

    /**
     * Adds the specified {@code ListNode} at the beginning of the linked list.
     * The new node becomes the head of the list. If the list was empty,
     * the new node is set as both the head and tail of the list.
     *
     * @param newNode the {@code ListNode} to be added at the beginning of the list.
     *                If {@code newNode} is {@code null}, the method does nothing.
     */
    @Override
    public void addFirst(ListNode newNode) {
        if (newNode == null) {
            return;
        }else if(head == null){
            head = tail = newNode;
        } else{
            newNode.setNext(head);
            head = newNode;
        }
        size++;
    }

    /**
     * Retrieves the first node in the linked list.
     * If the list is empty, returns {@code null}.
     *
     * @return the head of the linked list, or {@code null} if the list is empty.
     */
    @Override
    public ListNode getFirst() {
        if(head == null){
            return null;
        }else{
            return head;
        }
    }

    /**
     * Removes and returns the first node in the linked list.
     * If the list is empty, returns {@code null}.
     * After removing the node, updates the head to the next node in the list.
     * If the list becomes empty after removal, the tail is also set to {@code null}.
     *
     * @return the first {@code ListNode} that was removed from the list,
     *         or {@code null} if the list was empty.
     */
    @Override
    public ListNode removeFirst() {
        if(head == null){
            return null;
        } else {
            ListNode first = head;
            head = head.getNext();
            first.setNext(null);
            size--;
            return first;
        }
    }

    /**
     * Adds the specified {@code ListNode} to the end of the linked list.
     * If the list is empty, the new node becomes both the head and the tail
     * of the list. Otherwise, the new node is appended after the current tail.
     *
     * @param newNode the {@code ListNode} to be added at the end of the list.
     *                If {@code newNode} is {@code null}, the method does nothing.
     */
    @Override
    public void addLast(ListNode newNode) {
        if(newNode == null){
            return;
        }else if (head == null) {
            head = tail = newNode;
        }else{
            tail.setNext(newNode);
            tail = newNode;
        }
        size++;
    }

    /**
     * Retrieves the last node in the linked list.
     * If the list is empty, returns {@code null}.
     *
     * @return the tail of the linked list, or {@code null} if the list is empty.
     */
    @Override
    public ListNode getLast() {
        if(head == null){
            return null;
        }else{
            return tail;
        }
    }

    /**
     * Removes and returns the last node in the linked list.
     * If the list is empty, returns {@code null}.
     * After removing the node, updates the tail to the previous node in the list.
     * If the list becomes empty after removal, both the head and tail are set to {@code null}.
     *
     * @return the last {@code ListNode} that was removed from the list,
     *         or {@code null} if the list was empty.
     */
    @Override
    public ListNode removeLast() {
        if(head == null){
            return null;
        }else if(size == 1){
            ListNode last = head;
            head = tail = null;
            size = 0;
            return last;
        }else{
            ListNode current = head;
            while(current.getNext() != tail){
                current = current.getNext();
            }
            ListNode last = tail;
            tail = current;
            tail.setNext(null);
            size--;
            return last;
        }
    }

    /**
     * Retrieves the {@code ListNode} at the specified index in the linked list.
     * If the index is out of bounds, returns {@code null}.
     *
     * @param index the zero-based position of the node to retrieve.
     *              Must be greater than or equal to 0 and less than the size of the list.
     * @return the {@code ListNode} at the specified index, or {@code null} if the index is invalid.
     */
    @Override
    public ListNode get(int index) {
        if(head == null || index < 0 || index >= size){
            return null;
        }else{
            ListNode current = head;
            int counter = 0;
            while(counter != index){
                current = current.getNext();
                counter++;
            }
            return current;
        }

    }

    /**
     * Inserts the specified {@code ListNode} at the given index in the linked list.
     * If the index is less than or equal to 0, the new node is added at the beginning of the list.
     * If the index is greater than or equal to the current size of the list, the new node is added at the end.
     * Otherwise, the new node is inserted at the specified position.
     *
     * @param newNode the {@code ListNode} to be inserted into the list.
     * @param index   the position at which the node is to be inserted.
     *                A value less than or equal to 0 results in the node being added at the start.
     *                A value greater than or equal to the current size of the list results in the node being
     *                added at the end.
     */
    @Override
    public void insert(ListNode newNode, int index) {
        if(newNode == null){
            return;
        }else if(head == null){
            head = tail = newNode;
        } else if (index <= 0) {
            addFirst(newNode);
        } else if(index >= size){
            addLast(newNode);
        } else {
            ListNode current = head;
            int counter = 0;
            while(counter != index - 1){
                current = current.getNext();
                counter++;
            }
            ListNode next = current.getNext();
            current.setNext(newNode);
            newNode.setNext(next);
        }
        size++;
    }


    /**
     * Removes and returns the {@code ListNode} at the specified index in the linked list.
     * If the index is less than 0, the first node is removed and returned.
     * If the index is greater than or equal to the size of the list, the last node is removed and returned.
     * Otherwise, the node at the specified index is removed and returned.
     * After removal, updates the linked list, including the head and tail references, if necessary.
     *
     * @param index the zero-based position of the node to remove. A value less than 0 results in the first node being removed;
     *              a value greater than or equal to the size of the list results in the last node being removed.
     * @return the {@code ListNode} that was removed from the list, or {@code null} if the list was empty.
     */
    @Override
    public ListNode remove(int index) {
        if(head == null){
            return null;
        } else if (index <= 0) {
            return removeFirst();
        } else if(index >= size){
            return removeLast();
        } else {
            ListNode current = head;
            int counter = 0;
            while(counter != index - 1){
                current = current.getNext();
                counter++;
            }
            ListNode next = current.getNext();
            current.setNext(current.getNext().getNext());
            next.setNext(null);
            size--;
            return next;
        }
    }

    /**
     * Clears the BrailleLinkedList by removing all nodes.
     *
     * <p>This method sets the head and tail of the list to null,
     * effectively removing all elements from the list.</p>
     */
    @Override
    public void clear() {
        head = tail = null;
    }

    /**
     *   Method is required for submission testing.
     *   DO NOT EDIT.
     */
    @Override
    public ListNode debugGetHead() {
        return head;
    }

    /**
     *   Method is required for submission testing.
     *   DO NOT EDIT.
     */
    @Override
    public ListNode debugGetTail() {
        return tail;
    }

}

