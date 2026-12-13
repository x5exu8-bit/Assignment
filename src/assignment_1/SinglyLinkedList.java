package assignment_1;

public class SinglyLinkedList<E> {
    private Node<E> head = null;
    private Node<E> tail = null;
    private int size = 0;

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size() == 0;
    }

    public void addFirst(E data) {
        Node<E> newNode = new Node<>(data, head);
        head = newNode;
        if (isEmpty())
            tail = head;
        size++;
    }

    public E getFirst() {
        if (isEmpty()) return null;
        return head.getData();
    }

    public E removeFirst() {
        if (isEmpty()) return null;
        E delete = head.getData();
        head = head.getNext();
        size--;
        if (isEmpty())
            tail = head;
        return delete;
    }

    public void addLast(E data) {
        Node<E> newNode = new Node<>(data, null);
        if (isEmpty())
            head = newNode;
        else
            tail.setNext(newNode);
        tail = newNode;
        size++;
    }

    public E getLast() {
        if (isEmpty()) return null;
        return tail.getData();
    }

    public E removeLast() {
        if (isEmpty()) return null;
        E delete = tail.getData();
        if (head == tail) {
            head = null;
            tail = head;
        } else {
            Node<E> temp = head;
            while (temp.getNext() != tail) {
                temp = temp.getNext();
            }
            temp.setNext(null);
            tail = temp;
        }
        size--;
        return delete;
    }

    public void display() {
        Node<E> temp = head;
        while (temp != null) {
            System.out.print(temp.getData() + "---->");
            temp = temp.getNext();
        }
        System.out.println("null");
    }
//////////////////////////////////////////////////////////////////////////////////////////////////////////////////

                              // Question 5: Write a function to concatenate two linked lists//

    public void concatenate(SinglyLinkedList<E> list2) {
        if (list2 == null || list2.isEmpty())
            return;
        if (this.isEmpty()) {
            this.head = list2.head;
            this.tail = list2.tail;
            this.size = list2.size;
        } else {
            this.tail.setNext(list2.head);
            this.tail = list2.tail;
            this.size += list2.size;
        }
    }
////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////

                          // Question 7: Write a function to search for element in singly linked list and return its position (1-based)

    public int searchPosition(E value) {
        Node<E> temp = head;
        int position = 1;
        while (temp != null) {
            if (temp.getData().equals(value))
                return position;
            temp = temp.getNext();
            position++;
        }
        return -1;
    }
    /////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////

                              // Question 9: Write a function to remove at specific position (0-based) from singly linked list
    public E removeAtPosition(int position) {
        if (isEmpty() || position < 0 || position >= size) {
            System.out.println("Position not found");
            return null;
        }
        if (position == 0) {
            return removeFirst();
        }
        if (position == size - 1) {
            return removeLast();
        }
        Node<E> temp = head;
        for (int i = 0; i < position - 1; i++) {
            temp = temp.getNext();
        }
        E delete = temp.getNext().getData();
        temp.setNext(temp.getNext().getNext());
        size--;
        return delete;
    }

    static class Node<E> {
        private E data;
        private Node<E> next;

        public Node(E data, Node<E> next) {
            this.data = data;
            this.next = next;
        }

        public E getData() {
            return data;
        }

        public void setData(E data) {
            this.data = data;
        }

        public Node<E> getNext() {
            return next;
        }

        public void setNext(Node<E> next) {
            this.next = next;
        }
    }
}
////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////