package assignment_1;

public class Arrayss {

    public void Traversal(int []a) {
        for (int i = 0; i < a.length; i++)
            System.out.println("Index[" + i + "]=" + a[i]);
    }
//////////////////////////////////////////////////////////////////////////////////////////////////////

                               // Question 1: Write a program to clone an array//

    public int[] cloneArray(int []a) {
        int []copy = new int[a.length];
        for (int i = 0; i < a.length; i++) {
            copy[i] = a[i];
        }
        return copy;
    }
//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////

                       // Question 3: Write a program in Java to remove a specific element from an array///

    public int[] removeSpecificElement(int []a, int svalue) {
        int index = -1;
        for (int i = 0; i < a.length; i++) {
            if (a[i] == svalue) {
                index = i;
                break;
            }
        }
        if (index == -1) {
            System.out.println("Element not found");
            return a;
        }
        int []newArr = new int[a.length - 1];
        int j = 0;
        for (int i = 0; i < a.length; i++) {
            if (i != index) {
                newArr[j] = a[i];
                j++;
            }
        }
        return newArr;
    }
}
///////////////////////////////////////////////////////////////////////////////////////////////////