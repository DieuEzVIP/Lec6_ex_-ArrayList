package Lec7_ArrayList;

import java.util.Scanner;
import java.util.Arrays;

public class ex9_Swap_Two_Elements_in_an_Array {

    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);
        int n, number;
        int index1, index2;
        System.out.print("Enter the number of element : ");
        n = keyboard.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.println("Enter element " + (i + 1));
            number = keyboard.nextInt();
            arr[i] = (int) number;
        }
        System.out.println("Enter index you want change 1 : ");
        index1 = keyboard.nextInt();
        System.out.println("Enter index you want change 2 : ");
        index2 = keyboard.nextInt();
        for (int i = 0; i < n; i++) {
            int temp = arr[index1];
            arr[index1] = arr[index2];
            arr[index2] = temp;
        }
        System.out.println("Array after change : "+Arrays.toString(arr));

    }
}
