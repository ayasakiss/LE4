package labE4;

import java.util.Scanner;

public class Question_1 {

	public static void main(String[] args) {
		// declare 
		double pointer = 0, GradeValue = 0, credit = 0, TotalCredit = 0, CGPA;
		char grade; 
		
		Scanner scanner = new Scanner(System.in);
		
	for (int i = 1; i <= 4; i++) { // for loop. the loop starts at 1 and repeats until number of loop =4. i++ means i increases by one after every loop
		System.out.println("Enter grade for subject " + i + " (A, B, C, D, F): "); // user input
		grade = scanner.next().toUpperCase().charAt(0); // toUpperCase(). used to allow user to input lower case letters. the program can read it as capital
		
		// nested if to convert the grades into point value
			if (grade == 'A')
				pointer = 4;
			else if (grade == 'B')
				pointer = 3;
			else if (grade == 'C')
				pointer = 2;
			else if (grade == 'D')
				pointer = 1;
			else if (grade == 'F')
				pointer = 0;
			else { System.out.println("Invalid grade entered! please enter valid grade (A-F)");
				   System.exit(i); // if user inputs other than (a-f) the program displays this message and the program stops
			}				
				 
		// user input for credit hours is still inside the for loop
		System.out.println("Enter credit hours for subject " + i + ":");
		credit = scanner.nextDouble();
		
		// calculation is also done inside the loop to match with the assigned beginning value of TotalCredit, credit, pointer, and GradeValue
		TotalCredit += credit;  // += essentially means TotalCredit = TotalCredit + credit. since its in the loop it essentially is TotalCredit = credit1 + credit2...
		GradeValue += pointer*credit; // same as TotalCredit. it adds pointer1*credit1 + pointer2*credit2...
		
	} 
	
	// CGPA calculation outside of loop since it does not need to repeat anymore
	CGPA = GradeValue/TotalCredit;
	//display CGPA
	System.out.println("CGPA = " + CGPA);
		
	scanner.close();
	
	} }
				 
			
			
	
	
		

	


