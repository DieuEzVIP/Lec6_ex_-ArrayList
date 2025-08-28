package Lec7_ArrayList;

import java.util.Scanner;
import java.util.ArrayList;

public class ex6_Unlimited_Data_Entry {

    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);
        int number;
        ArrayList<Integer> numbers = new ArrayList<>();
        int sum = 0;
        System.out.println("Enters integers ( enter -1 = exit ) ");
        while (true) {
            number = keyboard.nextInt();
            if(number==-1)
            {
                break;
            }
            numbers.add(number);
        }

        for (int n : numbers) {
            sum += n;
        }
    System.out.print("Number entered : " + numbers);
        System.out.println("The sum is : " + sum);
        keyboard.close();
    }
}
