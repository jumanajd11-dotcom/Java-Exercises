import java.util.Arrays;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

/* 1.Write a Java program to test if the first and the last element of an array of integers are same.
    The length of the array must be greater than or equal to 2
    Test Data: array = 50, -20, 0, 30, 40, 60, 10 Sample Output: false*/

     Integer [] number = {50,-20,0,30,40,60,10};
        if (number.length >= 2) {
            if (number[0] == number[number.length - 1]) {
                System.out.println("true");
            } else {
                System.out.println("false");
            }
        }

/* 2.Write a Java program to find the numbers greater than the average of the numbers of a given array.
Original Array: [1,4, 17, 7, 25, 3, 100]

Expected Output:
The average of the said array is:
22.0 The numbers in the said array that are greater than the average are: 25 100*/

        Integer[] n = {1, 4, 17, 7, 25, 3, 100};
        int sum = 0;
        for (int i = 0; i < n.length; i++) {
            sum = sum + n[i];
        }
        double average = (double) sum / n.length;
        System.out.println("The average of the said array is: " + average);
        System.out.print("The numbers in the said array that are greater than the average are: ");
        for (int i = 0; i < n.length; i++) {
            if (n[i] > average) {
                System.out.print(n[i] + " ");
            }
        }
        System.out.println("");

/* 3.Write a Java program to get the larger value between first and last element of an array of integers.
Original Array: [20, 30, 40]

Sample Output:
Larger value between first and last element: 40*/

        Integer[] arr = {20, 30, 40};
        int larger = Math.max(arr[0], arr[arr.length - 1]);
        System.out.println("Larger value between first and last element: " + larger);

/* 4.Write a Java program to swap the first and last elements of an array and create a new array.
Original Array:[20, 30, 40]

Sample Output:
New array after swapping the first and last elements: [40, 30, 20]*/
        Integer[] original = {20, 30, 40};
        Integer[] swapped = new Integer[3];

        swapped[0] = original[2];
        swapped[1] = original[1];
        swapped[original.length-1] = original[0];

        System.out.println("New array after swapping the first and last elements:" +
                " [" + swapped[0] + ", " + swapped[1] + ", " + swapped[2] + "]");

/* 5. Write a program that places the odd elements of an array before the even elements.
Original Array:[2,3,40,1,5,9,4,10,7]

Sample Output:
[3,1,5,9,7,2,40,4,10]*/

        Integer[] element = {2, 3, 40, 1, 5, 9, 4, 10, 7};
        for (int i = 0; i < element.length; i++) {
            if (element[i] % 2 != 0) {
                System.out.print(element[i] + " ");
            }
        }
        for (int i = 0; i < element.length; i++) {
            if (element[i] % 2 == 0) {
                System.out.print(element[i] + " ");
            }
        }
        System.out.println("");

/* 6. Write a program that test the equality of two arrays.
[2,3,6,6,4] [2,3,6,6,4]

Sample Output: true*/
      Integer [] arr1 = {2,3,6,6,4};
      Integer [] arr2 = {2,3,6,6,4};
      if(Arrays.equals(arr1, arr2)){
          System.out.println("true");
      }
      else{
          System.out.println("false");
      }
    }
}
