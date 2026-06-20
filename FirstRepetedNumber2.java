package test;

import java.util.ArrayList;
import java.util.HashSet;

public class FirstRepetedNumber2 {

    public static void main(String[] args) {

        ArrayList<Integer> nums = new ArrayList();

        nums.add(12);
        nums.add(14);
        nums.add(13);
        nums.add(12);
        nums.add(13);

        HashSet<Integer> set = new HashSet();

        int result = -1;

        for (int num : nums) {

            if (set.contains(num)) {
                result = num;
                break;
            }

            set.add(num);
        }

        System.out.println("First repeated number : " + result);
    }
}