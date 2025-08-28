package Ex6_Array;

import java.util.Scanner;

public class ex1_Find_the_Maximum_and_Minimun_Number {

    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);
        int[] arrayint = new int[10];
        int n, number;
        System.out.print("Enter size array (1 - 10) : ");
        n = keyboard.nextInt();
        for (int i = 0; i < n; i++) {
            System.out.print("Enter number " + (i + 1) + " : ");
            number = keyboard.nextInt();
            arrayint[i] = (int) number;
        }
// lưu ý phải khai báo sau khi nhập giá trị , tại vì khai báo trước thì min sẽ nhận = 0 
        int max = arrayint[0];
        int min = arrayint[0];

        for (int i = 0; i < n; i++) {
            if (arrayint[i] > max) {
                max = arrayint[i];
            }
        }
        System.out.println("Max number in array is : " + max);
        for (int i = 0; i < n; i++) {
            if (arrayint[i] < min) {
                min = arrayint[i];
            }
        }
        System.out.println("Min number in array is : " + min);
    }
}
