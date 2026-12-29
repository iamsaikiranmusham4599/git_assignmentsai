package day3;

public class Program1_factorial {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num = 7;
		int fact=1;
		int count=1;
		while(count<=num) {
			fact=fact*count;
			if(count<num)
				System.out.print(count+"*");
			else
				System.out.print(count);
			count++;
		}
		System.out.print("="+fact);
	}

}
