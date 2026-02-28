package day2;

public class FizzBuzz {

	public static void main(String[] args) {
		for(int i=1;i<51;i++) {
			//			System.out.print(i + " ");
			if(i%3==0 && i%5==0) {
				System.out.print("FIZZ-BUZZ ");
			} else if (i%5== 0){
				System.out.print("buzz ");
			} else if (i%3==0 ) {
				System.out.print("fizz ");
			} else {
				System.out.print(i +" ");
			}
		}
	}

}


