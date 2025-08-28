package Lec7_ArrayList;

import java.util.ArrayList;
import java.util.Arrays;

public class ex15_Convert_Between_Array_and_ArrayList {

    // 1. Chuyển từ mảng String[] sang ArrayList<String>
    public static ArrayList<String> arrayToArrayList(String[] arr) {
        ArrayList<String> list = new ArrayList<>();
        for (String s : arr) {   // duyệt từng phần tử trong mảng
            list.add(s);         // thêm vào ArrayList
        }
        return list;
    }

    // 2. Chuyển từ ArrayList<String> sang mảng String[]
    public static String[] arrayListToArray(ArrayList<String> list) {
        // toArray(T[] a) sẽ tạo mảng mới có cùng kích thước và copy phần tử
        return list.toArray(new String[0]);
    }

    public static void main(String[] args) {
        // --- Test 1: Array -> ArrayList ---
        String[] arr = {"Ann", "Bob"};
        ArrayList<String> list1 = arrayToArrayList(arr);
        System.out.println("ArrayList from array: " + list1);

        // --- Test 2: ArrayList -> Array ---
        ArrayList<String> list2 = new ArrayList<>();
        list2.add("Charles");
        list2.add("David");
        String[] newArr = arrayListToArray(list2);
        System.out.println("Array from ArrayList: " + Arrays.toString(newArr));
    }
}
