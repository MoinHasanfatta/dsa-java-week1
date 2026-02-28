package day1;

public class IfElseDemo {

	public static void main(String[] args) {
		int a = 267;
		int b = 75;
		int c = 162;
		if(a > b && a > c) {
			System.out.println("A is biggest "+ a);
		}else if (b > a && b > c) {
			System.out.println("B is biggest "+ b);
		}else {
			System.out.println("C is biggest "+ c);
		}
		// if else + logical and that shows which 
		// number is greatest

	}

}
