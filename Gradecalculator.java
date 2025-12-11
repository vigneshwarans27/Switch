package Switch;

public class Gradecalculator {

	public static void main(String[] args) {
		int mark = 80;
		switch(mark) {
		case 100:
		case 90:	
			System.out.println("grade A");
			break;
		case 80:
			System.out.println("grade B");
			break;
		case 70:
			System.out.println("grade C");
			break;
		case 60:
		case 50:
			System.out.println("grade D");
			break;
		default:
			System.out.println("fail");
			
		}
				

	}

}
