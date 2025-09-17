/*
 * Class: CMSC203 
 * Instructor: Khandan Monshi
 * Description: 
 * Due: 9/DD/2025
 * Platform/compiler: Eclipse
 * I pledge that I have completed the programming assignment independently. I have not copied the code from a student or any source. I have not given my code to any student.
 * Print your Name here: Samantha/Gosley Brodkin
*/
import java.util.Scanner;
import java.io.*;
public class ESPGame {

	public static void main(String[] args) {
		try {
		PrintWriter write = new PrintWriter("EspGameResults.txt");
		String userName;
		String dueDate;
		String userDesc;
		boolean inLoop = true;
		File colorsFile = new File ("colors.txt");
		String color1 = "test";
		String color2 = "test";
		String color3 = "test";
		String color4 = "test";
		String color5 = "test";
		String color6 = "test";
		String color7 = "test";
		String color8 = "test";
		String color9 = "test";
		String color10 = "test";
		String color11 = "test";
		String color12 = "test";
		String color13 = "test";
		String color14 = "test";
		String color15 = "test";
		String color16 = "test";
		Scanner fileScanner = new Scanner(colorsFile);
		Scanner keyboardReader = new Scanner(System.in);
		String optionSelect;
		String yesNo;
		int correctAnswer;
		int numCorrect = 0;
		String chosenColor = "filler";
		String userGuess;
		int numOptions = 0;
		boolean inputIsValid = false;
		int i=1;
		while (i<=16){
			 switch (i) {
			 case 1:
				 color1 = fileScanner.nextLine();
				 i++;
			 case 2: 
				 color2 = fileScanner.nextLine();
				 i++;
			 case 3:
				 color3 = fileScanner.nextLine();
				 i++;
			 case 4: 
				 i++;
				 color4 = fileScanner.nextLine();
			 case 5:
				 i++;
				 color5 = fileScanner.nextLine();
			 case 6:
				 i++;
				 color6 = fileScanner.nextLine();
			 case 7:
				 i++;
				 color7 = fileScanner.nextLine();
			 case 8:
				 i++;
				 color8 = fileScanner.nextLine();
			 case 9:
				 i++;
				 color9 = fileScanner.nextLine();
			 case 10:
				 i++;
				 color10 = fileScanner.nextLine();
			 case 11:
				 i++;
			 	 color11 = fileScanner.nextLine();
			 case 12:
				 i++;
				 color12 = fileScanner.nextLine();
			 case 13:
				 i++;
				 color13 = fileScanner.nextLine();
			 case 14:
				 i++;
				 color14 = fileScanner.nextLine();
			 case 15:
				 i++;
				 color15 = fileScanner.nextLine();
			 case 16: 
				 color16 = fileScanner.nextLine();
				 i++;
			 }
		}
		System.out.println("Welcome to ESPGame!");
		while (inLoop) {
			do {
				System.out.println("Please choose a setting: \na) Choose from one of 16 colors. \nb) Choose from one of 10 colors. \nc) Choose from one of 5 colors. \nd) Exit.");
				optionSelect = keyboardReader.nextLine();
				if(optionSelect.equalsIgnoreCase("a")) {
					numOptions = 16;
					System.out.print("Your options are: Black, White, Gray, Silver, Maroon, Red, Purple, Fuschia, Green, Lime, Olive, Yellow, Navy, Blue, Teal, and Aqua.");
					inputIsValid = true;
				} else if(optionSelect.equalsIgnoreCase("b")) {
					numOptions = 10;
					System.out.print("Your options are: Black, White, Gray, Silver, Maroon, Red, Purple, Fuschia, Green, and Lime.");
					inputIsValid = true;
				} else if(optionSelect.equalsIgnoreCase("c")) {
					numOptions = 5;
					System.out.print("Your options are: Black, White, Gray, Silver, and Maroon.");
					inputIsValid = true;
				} else if(optionSelect.equalsIgnoreCase("d")) {
					inLoop = false;
					inputIsValid = true;
				} else {
					inputIsValid = false;
					System.out.print("Invalid input. ");
				}
			} while(!inputIsValid);
			if(optionSelect.equalsIgnoreCase("d")) {
				break;
			}
			numCorrect = 0;
			for(int j=0; j<3;j++) {	
				inputIsValid = false;
				correctAnswer = (int)(1+Math.random()*numOptions);
				switch(correctAnswer) {
					case 1:
						chosenColor = color1;
						break;
					case 2:
						chosenColor = color2;
						break;
					case 3:
						chosenColor = color3;
						break;
					case 4:
						chosenColor = color4;
						break;
					case 5:
						chosenColor = color5;
						break;
					case 6:
						chosenColor = color6;
						break;
					case 7:
						chosenColor = color7;
						break;
					case 8:
						chosenColor = color8;
						break;
					case 9:
						chosenColor = color9;
						break;
					case 10:
						chosenColor = color10;
						break;
					case 11:
						chosenColor = color11;
						break;
					case 12:
						chosenColor = color12;
						break;
					case 13:
						chosenColor = color13;
						break;
					case 14:
						chosenColor = color14;
						break;
					case 15:
						chosenColor = color15;
						break;
					case 16:
						chosenColor = color16;
						break;
				}
				do{
					System.out.print("Please guess a color: ");
					userGuess = keyboardReader.nextLine();
					if(userGuess.equalsIgnoreCase(color1)||userGuess.equalsIgnoreCase(color2)||userGuess.equalsIgnoreCase(color3)||userGuess.equalsIgnoreCase(color4)||userGuess.equalsIgnoreCase(color5)) {
						inputIsValid = true;
						if(userGuess.equalsIgnoreCase(chosenColor)) {
							System.out.println("Correct!");
							numCorrect++;
						} else{
							System.out.println("Incorrect, the correct answer was " + chosenColor);
						}
					} else {
						System.out.print("Invalid response given. ");
					}
				} while (!inputIsValid);
			}
		System.out.println("Game over! You guessed " + numCorrect + " out of 3 correct.");
		inputIsValid = false;
		do {
			System.out.print("Would you like to play again? (y/n)");
			yesNo = keyboardReader.nextLine();
			if(yesNo.equalsIgnoreCase("n")) {
				inputIsValid = true;
				inLoop = false;
			} else if(yesNo.equalsIgnoreCase("y")) {
				inputIsValid = true;
			} else {
				System.out.print("Invalid input. Please try again. ");
			}
		} while(!inputIsValid);
		
		}
		System.out.print("Enter your name: ");
		userName = keyboardReader.nextLine();
		System.out.print("Enter a description of yourself: ");
		userDesc = keyboardReader.nextLine();
		System.out.print("Enter the due date: ");
		dueDate = keyboardReader.nextLine();
		System.out.println("User name: " + userName);
		System.out.println("User description: " + userDesc);
		System.out.print("Due date: " + dueDate);
		write.println("Game Over");
		write.println("You guessed " + numCorrect + " out of 3 correct");
		write.println("User name: " + userName);
		write.println("User description: " + userDesc);
		write.print("Due date: " + dueDate);
		write.close();
		} catch(FileNotFoundException error) {
			System.out.print("File not found.");
		}

	}

}
