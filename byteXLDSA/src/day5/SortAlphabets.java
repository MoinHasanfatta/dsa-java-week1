package day5;

import java.util.Arrays;

public class SortAlphabets {

	public static void main(String[] args) {
		String s = "helloworld";
		//dehllloorw
		// Convert the String to a character array
		char [] arr = s.toCharArray();
//		System.out.println(s.charAt(2));
		// Sort the characters in array
		Arrays.sort(arr);
		// Convert sorted characters array back to String
		s = new String(arr);
		System.out.print(s);

	}

}
