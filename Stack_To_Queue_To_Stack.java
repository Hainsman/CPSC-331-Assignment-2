package assignment2;
import java.util.*;

public class Stack_To_Queue_To_Stack {

    // Step 1: Inserting the random numbers created in main() to a stack (reversed array)
    public static void Unsorted_Stack(int[] array) {
        Stack<Integer> stack = new Stack<>();
        for (int num : array) {
            stack.push(num);
        }
        // Reverse the array to mimic stack order
        for (int i = 0; i < array.length; i++) {
            array[i] = stack.pop();
        }
    }

    // Step 2: Pop the numbers and enqueue in the queue (maintain original order)
    public static void Stack_To_Queue(int[] array) {
        Queue<Integer> queue = new LinkedList<>();
        // Maintain original order to simulate queue
        for (int num : array) {
            queue.add(num);
        }
        // Copy queue back to array for demonstration
        int i = 0;
        for (int num : queue) {
            array[i++] = num;
        }
    }

    // Step 3: Sort the queue using insertion sort in descending order
    public static void Sorting_Queue(int[] array) {
        // Insertion Sort Algorithm in Descending Order
        for (int i = 1; i < array.length; i++) {
            int j = i;
            while (j > 0 && array[j] > array[j - 1]) {
                int temp = array[j];
                array[j] = array[j - 1];
                array[j - 1] = temp;
                j--;
            }
        }
    }

    // Step 4: Push sorted numbers to get a sorted stack (reversed array again)
    public static void Sorted_Stack(int[] array) {
        Stack<Integer> stack = new Stack<>();
        for (int num : array) {
            stack.push(num);
        }
        // Reverse the array to mimic sorted stack order
        for (int i = 0; i < array.length; i++) {
            array[i] = stack.pop();
        }
    }

    public static void main(String[] args) {
        Random random = new Random();
        int[] randomNumbers = new int[10]; // Array to store 10 random numbers

        // Generate random numbers and store them in the array
        for (int i = 0; i < randomNumbers.length; i++) {
            randomNumbers[i] = random.nextInt(100) + 1;
        }

        // Print the generated random numbers
        System.out.println("Unsorted Numbers: ");
        for (int number : randomNumbers) {
            System.out.print(number + " ");
        }
        System.out.println();

        // Call the functions to execute the steps
        Unsorted_Stack(randomNumbers);
        System.out.println("Unsorted numbers in Stack: ");
        printArray(randomNumbers);

        Stack_To_Queue(randomNumbers);
        System.out.println("Unsorted numbers in Queue: ");
        printArray(randomNumbers);

        Sorting_Queue(randomNumbers);
        System.out.println("Sorted numbers in Queue: ");
        printArray(randomNumbers);

        Sorted_Stack(randomNumbers);
        System.out.println("Sorted numbers in Stack: ");
        printArray(randomNumbers);
    }

    // Utility method to print an array
    public static void printArray(int[] array) {
        for (int num : array) {
            System.out.print(num + " ");
        }
        System.out.println();
    }
}
