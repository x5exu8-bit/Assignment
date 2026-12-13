package assignment_1;

public class Assignment1 {
    public static void main(String[] args) {
        Arrayss arr = new Arrayss();
        int []numbers = {1, 2, 13, 4, 5, 8, 6, 3, 15};

    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////

                                   // Question 1: Write a program to clone an array

        System.out.println("Question 1: Clone Array");
        int []cloned = arr.cloneArray(numbers);
        arr.Traversal(cloned);

///////////////////////////////////////////////////////////////////////////////////////////////////////////////////////

                          // Question 3: Write a program in Java to remove a specific element from an array

        System.out.println("\nQuestion 3: Remove Specific Element (13)");
        int []afterRemove = arr.removeSpecificElement(numbers, 13);
        arr.Traversal(afterRemove);


/////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
                       // ==================== SINGLY LINKED LIST (Q5, Q7, Q9) ====================

        SinglyLinkedList<Integer> sll1 = new SinglyLinkedList<>();
        sll1.addLast(10);
        sll1.addLast(20);
        sll1.addLast(30);

        SinglyLinkedList<Integer> sll2 = new SinglyLinkedList<>();
        sll2.addLast(40);
        sll2.addLast(50);


////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////

                                // Question 5: Write a function to concatenate two linked lists//

        System.out.println("\nQuestion 5: Concatenate Two Singly Linked Lists");
        sll1.concatenate(sll2);
        sll1.display();


///////////////////////////////////////////////////////////////////////////////////////////////////////////////////////

                                // Question 7: Write a function to search for element in singly linked list and return its position

        System.out.println("\nQuestion 7: Search Position in Singly Linked List (value = 30)");
        System.out.println("Position: " + sll1.searchPosition(30));


////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////

                               // Question 9: Write a function to remove at specific position from singly linked list//

        System.out.println("\nQuestion 9: Remove at Position 2 from Singly Linked List");
        System.out.println("Removed: " + sll1.removeAtPosition(2));
        sll1.display();

////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    }
}

//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////