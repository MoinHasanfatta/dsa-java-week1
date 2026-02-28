package day2;

import java.util.Scanner; 

public class InputFromUser {

	public static void main(String[] args) {
		System.out.println("What is your name?");
		Scanner ganga = new Scanner(System.in);
		String myName = ganga.nextLine();
		System.out.println("My name is "+ myName);
		System.out.println("How old are you?");
		int myAge = ganga.nextInt();
		System.out.println("I am "+ myAge +" years old");
		ganga.close();

	}

}
