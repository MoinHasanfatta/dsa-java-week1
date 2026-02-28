package day3;

public class Palindrome {

	public static void main(String[] args) {
		String name = "raceca"; // acecar
		String rev = "";
		for(int i=name.length()-1;i>=0;i--) {
			rev = rev+name.charAt(i);
		}
		if(name.equalsIgnoreCase(rev)) {
			System.out.println("Its Palindrome");
		}else {
			System.out.println("Not Palindrome");
		}
		System.out.println(rev);
		
		

	}

}
