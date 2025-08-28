package Lec7_ArrayList;
import java.util.ArrayList ; 
import java.util.Scanner;
public class ex7_Remove_Duplicate_Elements {
    public static ArrayList<Integer> removeduplicate (ArrayList<Integer> list ) {
        ArrayList<Integer> result = new ArrayList<>();
        for(int num : list)
        {
            if(!result.contains(num))
            {
                result.add(num);
            }
        }
            return result;
    }
    public static void main(String[] args) {
        ArrayList<Integer> numbers = new ArrayList<>();
        Scanner keyboard = new Scanner(System.in);
        int number;
        while(true)
        {
            number = keyboard.nextInt();
            if(number==-1)
            {
                break;
            }
            numbers.add(number);
        }
        ArrayList<Integer> noDuplicate = removeduplicate(numbers);
        System.out.println(noDuplicate);
    }
}
