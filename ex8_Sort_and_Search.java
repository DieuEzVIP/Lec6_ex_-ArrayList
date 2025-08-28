package Lec7_ArrayList;

import java.util.Scanner;
import java.util.Arrays;

public class ex8_Sort_and_Search {

    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);
        int n, number;
        System.out.println("Enter the number of elements : ");
        n = keyboard.nextInt();
        int[] array = new int[n];
        for (int i = 0; i < n; i++) {
            number = keyboard.nextInt();
            array[i] = (int) number;
        }
        Arrays.sort(array);
        int x, index = -1;
        System.out.println("Find index number : ");
        x = keyboard.nextInt();
        for (int i = 0; i < n; i++) {

            if (array[i] == x) {
                index = i;
                break;
            }
        }
        System.out.println("Index : " + index);

    }
}
