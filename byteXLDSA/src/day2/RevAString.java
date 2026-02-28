package day2;

public class RevAString {

	public static void main(String[] args) {
		String og = "welcome";
		String rev = "";
		System.out.println("Original String is "+ og);
		for(int i=og.length()-1;i>=0;i--) {
//			System.out.println(og.charAt(i));
			rev +=  og.charAt(i);
		}
		System.out.println("The Reverse is "+ rev);
		// emoclew

	}

}
