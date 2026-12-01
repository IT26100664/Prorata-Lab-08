import java.util.Scanner;

public class IT26100664Lab8Q1B{
	public static void main(String[] args){
		Scanner input = new Scanner(System.in); // user input get variable
		
		int myArray[] = new int[5];
		int evenArray[] = new int[5];
		
			System.out.println("Enter 5 Numbers");
		for(int i = 0; i < myArray.length; i++){
			System.out.print("Enter Number " + (i + 1) + ": ");
			myArray[i] = input.nextInt();
		}
		
		System.out.println();
		// print arrry
		System.out.println("myArray Contents:");
		for(int j = 0; j < myArray.length; j++){
				System.out.print(myArray[j] + " " );
			
		}
	
		//check even arrry
	
		int index = 0;
		for(int count = 0; count < myArray.length; count++){
			if(myArray[count] % 2 == 0){
			evenArray[index] = myArray[count];
			index++;
			}
			
		}
		//disply even arrry
		System.out.println("\n\nevenArr Contents:");
		for(int i = 0; i< evenArray.length; i++){
			System.out.print(evenArray[i] + " ");
		}
		
	}
}