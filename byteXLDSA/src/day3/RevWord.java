package day3;

public class RevWord {

	public static void main(String[] args) {
		String input = "I love java";
		
		System.out.println(input);
		// split the String into words
		String[] words = input.split(" ");
		// Rev the words
		for(int i=words.length-1;i>=0;i--) {
			System.out.print(words[i]+ " ");
		}
		

	}

}
