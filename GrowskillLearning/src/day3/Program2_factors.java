package day3;

public class Program2_factors {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num=12;
		int count=1;
		while(count<=num)
		{
			if(num%count==0)
				System.out.print(count+",");
			count++;
		}

	}

}
