package Ex6_Array;

import java.util.Scanner;

public class ex2_Reverse_an_Array {

    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);
        int n, number;
        int[] arrayint = new int[10];
        int[] reservearrayint = new int[10];

        System.out.print("Enter the number of element in array : ");
        n = keyboard.nextInt();
        for (int i = 0; i < n; i++) {
            System.out.println("Enter number " + (i + 1) + " : ");
            number = keyboard.nextInt();
            arrayint[i] = (int) number;
        }
        System.out.println("Array after reserve : ");
        for(int i = 0 ; i < n ; i++)
        {
            reservearrayint[i] = arrayint[n-1-i] ;
            System.out.print(reservearrayint[i]+" ");
        }

    }
}
