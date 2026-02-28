package day3;

import java.util.Arrays;

public class Anagram {

	public static void main(String[] args) {
		String s1 = "care"; 
		String s2 = "race";
		// convert String to char array
		char []a = s1.toCharArray();
		char []b = s2.toCharArray();
		//sort both
		Arrays.sort(a);
		Arrays.sort(b);
		// check
		if(Arrays.equals(a, b)) {
			System.out.println("Anagrams");
		}else {
			System.out.println("not Anagrams");
		}

	}

}
