package day3;

public class CountChar {

	public static void main(String[] args) {
		String fruit = "pineapple";
		char target = 'e';
		int count = 0;
		for(int i=0;i<fruit.length();i++) {
			if(fruit.charAt(i)== target)
				count++;
		}
		System.out.println("The count of "+ target + " in " + fruit +" is " + count);
		

	}

}
