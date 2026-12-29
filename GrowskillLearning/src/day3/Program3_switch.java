package day3;

public class Program3_switch {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
			char symbol='+';
			int num1=20;
			int num2=6;
			switch(symbol) {
			case '+' : System.out.println(num1+num2);break;
			case '-' : System.out.println(num1-num2);break;
			case '*' : System.out.println(num1*num2);break;
			case '/' : System.out.println((num1*1.0)/num2);break;
			case '%' : System.out.println(num1%num2);break;
			}
	}

}
