package test;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;

public class FirstRepetedNumber {
	public static void main(String[] args) {
		ArrayList<Integer> nums = new ArrayList();
		nums.add(12);
		nums.add(14);
		nums.add(13);
		nums.add(12);
		nums.add(13);
		
		HashMap<Integer,Integer> map = new LinkedHashMap();
		
		for(int num:nums) {
			 map.put(num, map.getOrDefault(num, 0) + 1);
		}
		for (int num:nums) {
			if(map.get(num) > 1) {
				System.out.println("First repeted Number is : " + num);
				break;
			}
			else {
				System.out.println(-1);
				break;
			}
		}
		
		
	}
}
