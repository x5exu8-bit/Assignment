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
    }
}

//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////