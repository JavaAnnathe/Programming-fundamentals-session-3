import java.util.Scanner;
public class ConditionalDemo2 {

	public static void main(String[] args) {
		Scanner s =new Scanner(System.in);
		System.out.println("Enter your feedback about food");
		int feedback  = s.nextInt();
		
		switch(feedback)
		{
		case 1:
			System.out.println("Food is not good");
			break;
		case 2:
			System.out.println("Food is average");
			break;
		case 3:
			System.out.println("Food is  good");
			break;
		case 4:
			System.out.println("Food is excellent");
			break;
		
		}

	}

}
