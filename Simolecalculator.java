package Switch;

import java.util.Scanner;

public class Simolecalculator {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("enter num 1:");
		int num1 = sc.nextInt();
		
		System.out.println("enter num 2:");
		int num2 = sc.nextInt();
		
		System.out.println("enter operator:");
		String operator = sc.next();
		switch(operator) {
		case"+":
			System.out.println(num1+num2);
			break;
		case"-":
			System.out.println( num1-num2);
			break;
		case"%":
			System.out.println( num1%num2);
			break;
		case"*":
			System.out.println(num1*num2);
			break;
		default:
			System.out.println("not a operator");
			
			
		}
		

	}

}
