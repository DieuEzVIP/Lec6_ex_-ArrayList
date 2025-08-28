package Lec7_ArrayList;

import java.util.Scanner;
import java.util.ArrayList;
import java.util.Arrays;
public class ex14_Removing_Elements_from_an_ArrayList_during_Iteration {
    public static void main(String[] args) {
      Scanner keyboard = new Scanner(System.in);
        System.out.println("Enter the number of element array : ");
        int n = keyboard.nextInt();
        ArrayList<Integer> list = new ArrayList<>();
        for(int i = 0 ; i < n ; i++)
        {
            System.out.println("Enter element "+(i+1)+" : ");
            list.add(keyboard.nextInt());
        }
        list.removeIf(x -> x >= 50);
        System.out.println("Array after remove : "+list);
    }
}
