package day3;

public class CountVowels {

	public static void main(String[] args) {
		String demo = "hello world";
		int vowelCount = 0;
		System.out.println(demo);
		for(int i=0;i<demo.length();i++) {
			char ch = demo.charAt(i);
			if(ch == 'a'||ch == 'e' || ch == 'i'||ch =='o'|| ch == 'u') {
				vowelCount++;
			}
		}
		System.out.println("Number of vowels in "+ demo + " is "+ vowelCount);
		

	}

}
