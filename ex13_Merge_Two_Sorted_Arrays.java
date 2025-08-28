package Lec7_ArrayList;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class ex13_Merge_Two_Sorted_Arrays {

    public static int[] sumofarr(int[] a1, int[] a2) {
        int[] result = new int[a1.length + a2.length];
        for (int i = 0; i < a1.length; i++) {
            result[i] = a1[i];
        }
        for (int i = 0; i < a2.length; i++) {
            result[a1.length + i] = a2[i];
        }
        Arrays.sort(result);
        return result;
    }

    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);
        System.out.println("Enter the number of element array 1  :");
        int n1 = keyboard.nextInt();
        int[] a1 = new int[n1];
        for (int i = 0; i < n1; i++) {
            System.out.println("Enter element " + (i + 1) + " : ");
            int number = keyboard.nextInt();
            a1[i] = number;            
        }
        System.out.println("Enter the number of element array 2 : ");
        int n2 = keyboard.nextInt();
        int[] a2 = new int[n2];
        for (int i = 0; i < n2; i++) {
            System.out.println("Enter element " + (i + 1) + " : ");
            int number = keyboard.nextInt();
            a2[i] = number;            
        }
        int[] newarr = sumofarr(a1, a2);
        System.out.print("Array after sum and sort : " + Arrays.toString(newarr));
    }
}
