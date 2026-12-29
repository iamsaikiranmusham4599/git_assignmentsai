package day3;

public class Program4_gcd {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
			int num1=12;
			int num2=36;
			;
			int gcd=1;
			int count=1;
			while(count<=num1) {
				if(num1%count==0 && num2%count==0) {
					gcd=count;
				}
				count++;
			}
			System.out.print(gcd);

	}

}
