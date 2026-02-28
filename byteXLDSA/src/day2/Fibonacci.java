package day2;

public class Fibonacci {

	public static void main(String[] args) {
		int num = 11;
		int first =0,second =1, next;
		for(int i=0;i<=num;i++) {
			System.out.print(first + " ");
			next = second + first;
			first=second;
			second=next;
		}

	}

}
