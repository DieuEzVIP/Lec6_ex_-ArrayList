package Lec7_ArrayList;

import java.util.Scanner;

public class ex11_Find_the_Second_Largest_Element {
    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);
        int n , number ; 
        System.out.println("Enter the number of element : ");
        n = keyboard.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.println("Enter number : ");
            number = keyboard.nextInt();
            arr[i] = number;
        }
        int max = Integer.MIN_VALUE;
        int smax = Integer.MIN_VALUE;
        for(int num : arr)
        {
            if(num > max)
            {
                smax = max ; 
                max = num;
            }
        }
        System.out.println("Second max : "+smax);
    }
}
