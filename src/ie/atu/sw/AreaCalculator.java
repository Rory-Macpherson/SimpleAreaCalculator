package ie.atu.sw;

import java.util.Scanner;

public class AreaCalculator {

	//instance variable 
	private Scanner scanner;
	
	public AreaCalculator() {
	scanner = new Scanner(System.in);
	
	
	processInput();
	
	}	
	
	public void calAreaCircle() {
		System.out.println("Enter the Radius>");
		String input = scanner.next();
		double radius = Double.parseDouble(input);
		double area = Math.PI * (radius * radius);
		System.out.println("Area of circle: " + area);
	}
	
	public void calcAreaTriangle() {
		System.out.println("Enter the Width>");
		String widthinput = scanner.next();
		double width = Double.parseDouble(widthinput);
		
		System.out.println("Enter the Height>");
		String heightinput = scanner.next();
		double height = Double.parseDouble(heightinput);
		double area = height * (width/2.0d);
		System.out.println("Area of a Triange: " + area);
		
	}

	
	private void processInput() {
		boolean menuRunning = true; /* if the menu is still going
	the boolean will remain true and keep the menu running
	*/
	while (menuRunning) {
		init();
	
		try {
			String option = scanner.next();
			int choice = Integer.parseInt(option);
			
			 if (choice == 1) {
				 calAreaCircle();
			 }else if (choice == 2) {
				 calcAreaTriangle();
			 }else if (choice == 3) {
				 System.out.println("Goodbye!");
				 menuRunning = false;
				
			} else {
				System.out.println("Invalid Selection! Please Try again or press 3 to exit.");
			
			}
			}catch (NumberFormatException error) {
				System.out.println("Invalid Selection! Please press enter to try again.");
			
			}
			}	
		}
	
		private void init() {
			System.out.println("--------------------------------");
			System.out.println("\tSimple Area Calculator");
			System.out.println("--------------------------------");
			System.out.println("Hit '1' for Area of a Circle");
			System.out.println("Hit '2' for Area of a Triangle");
			System.out.println("Hit '3' to quit.");
			System.out.println("Select [1-3]>");
		}
			public static void main(String[] args) {
				new AreaCalculator();	
	}
	}