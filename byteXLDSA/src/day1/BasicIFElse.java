package day1;

public class BasicIFElse {

	public static void main(String[] args) {
		int age = 35;
		if(age < 18) {
			System.out.println("Cannot Vote");
		} else if(age < 30) {
			System.out.println("Choose your leader carefully");
		} else {
			System.out.println("Please vote");
		}
		// age < 18 cannot vote 
		// age is between 19-30 
		// "Choose your leader carefully"
		// else please vote

	}

}
