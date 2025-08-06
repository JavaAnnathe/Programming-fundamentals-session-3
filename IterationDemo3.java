import java.util.Scanner;
public class IterationDemo3 {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		int myNumber=7;
		int userGuess=0;
		int counter=0;
		do{
			System.out.println("Enter any number between 1 to 10");
			userGuess=s.nextInt();
			counter++;
		}
		while(userGuess!=myNumber);
		System.out.println("You took "+counter+" times to find out");
		
		
	}

}
