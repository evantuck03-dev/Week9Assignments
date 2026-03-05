/* Evan Tuck
3/4/2026
CS145
Bubble Sort Lab */

import java.util.Arrays;

public class BubbleSort {
    public static void main(String[] args) {
        int[] original = {64, 32, 49, 12, 33, 12, 90, 2}; //initializes array and fills it with data
        int[] array = {64, 32, 49, 12, 33, 12, 90, 2}; // same array
        for (int i = 0; i < array.length - 1; i++) { // outer loop for number of passes
            for (int j = 0; j < array.length - 1 - i; j++) { // inner loop for data analysis
                if (array[j] > array[j + 1]) { //swap data units if they are in decreasing order
                    int temp = array[j]; 
                    array[j] = array[j + 1];
                    array[j + 1] = temp;
                }
            }
        }
        System.out.println("Original: " + Arrays.toString(original) + "\nSorted: " + Arrays.toString(array)); // print original array vs new array
    }
}
