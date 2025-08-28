package Ex6_Array;

import java.util.Scanner;

public class ex3_Count_Occurrences {

    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);
        int[] arrayint = new int[20];
        int n, number;
        System.out.print("Enter the number of element : ");
        n = keyboard.nextInt();
        for (int i = 0; i < n; i++) {
            System.out.println("Enter number " + (i + 1) + " : ");
            number = keyboard.nextInt();
            arrayint[i] = (int) number;
        }
        int x ;
        int count = 0 ; 
        System.out.print("Enter th number to find : ");
        x = keyboard.nextInt();
        for(int i = 0 ; i < n ; i ++)
        {
            if(arrayint[i] == x)
                count+=1;
        }
        System.out.print("The number "+x+" appears "+count+" times.");
    }
}
