package Lec7_ArrayList;

import java.util.Scanner;
import java.util.Arrays;
import java.util.ArrayList;
public class ex10_Concatenate_Two_Arrays {
    public static int[] concatenate(int[] a1 , int[] a2)
    {
        int[] result = new int[a1.length+a2.length];
        for(int i = 0 ; i<a1.length;i++)
        {
            result[i] = a1[i];
        }
        for (int i = 0; i < a2.length; i++) {
            result[a1.length+i] = a2[i];
        }
        return result;
    }
    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);
        System.out.println("Enter number of element array 1 : ");
        int n1 = keyboard.nextInt();
        int number1;
        int[] a1 = new int[n1];
        for(int i = 0 ; i < n1 ; i++)
        {
            System.out.print("Enter element "+(i+1));
            number1 = keyboard.nextInt();
            a1[i] = number1;
        }
        System.out.println("Enter number of element array 2 : ");
        int n2 = keyboard.nextInt();
        int number2;
        int[] a2 = new int[n2];
        for (int i = 0; i < n2; i++) {
            System.out.print("Enter element "+(i+1));
            number2 = keyboard.nextInt();
            a2[i] = number2;
        }
        int[] newArray = concatenate(a1,a2);
        System.out.println("New array : " + Arrays.toString(newArray));
    }
    
}
