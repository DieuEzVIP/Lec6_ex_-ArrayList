package Ex6_Array;

import java.util.ArrayList;
import java.util.Scanner;
import java.util.Arrays;

public class ex5_Filter_Even_Numbers_Array_ArrayList {

    public static ArrayList<Integer> filterEvenNumbers(int[] arr) {
        ArrayList<Integer> evenList = new ArrayList<>();
        for (int num : arr) {
            if (num % 2 == 0) {
                evenList.add(num);
            }

        }
        return evenList;
    }

    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);
        int n;
        System.out.print("Enter number of elements: ");
        n = keyboard.nextInt();

        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Enter element " + (i + 1) + " : ");
            arr[i] = keyboard.nextInt();
        }
            ArrayList<Integer> evenNumbers = filterEvenNumbers(arr);
            System.out.println("Input array : "+Arrays.toString(arr));
            System.out.println("Even number : "+evenNumbers);
    }
}
