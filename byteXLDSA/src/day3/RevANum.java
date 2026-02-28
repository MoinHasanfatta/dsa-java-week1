package day3;

public class RevANum {

	public static void main(String[] args) {
		int num = 123578; // 875321
		System.out.println("My original num is "+ num);
		int revNum =0,r;
		while(num>0) {
			r = num%10;
			revNum = revNum * 10 + r;
			num= num/10;
		}
			System.out.println("My reverse num is "+ revNum);
//			System.out.println("My original num is "+ num);
		}

	}


