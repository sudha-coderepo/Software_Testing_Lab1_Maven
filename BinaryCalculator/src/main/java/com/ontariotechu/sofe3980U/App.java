package com.ontariotechu.sofe3980U;

import org.joda.time.LocalTime;
import java.util.Scanner;

/**
 * Hello world!
 *
 */
public class App 
{
	/**
	* Main program:  The entry point of the program. The local time will be printed first,
	*      Then it will prompt the user to enter two binary variables and perform operations.
	*
	* @param args: not used
	*/
    public static void main( String[] args )
    {
		LocalTime currentTime = new LocalTime();
		System.out.println("The current local time is: " + currentTime);
		
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("Welcome to the Binary Calculator!");
		
		System.out.print("Please enter the first binary number: ");
		String input1 = scanner.nextLine();
		Binary binary1 = new Binary(input1);
		System.out.println("First binary number is: " + binary1.getValue());
		
		System.out.print("Please enter the second binary number: ");
		String input2 = scanner.nextLine();
		Binary binary2 = new Binary(input2);
		System.out.println("Second binary number is: " + binary2.getValue());
		
		System.out.println("\n--- Performing Operations ---");
		
		Binary sum = Binary.add(binary1, binary2);
		System.out.println("1. Summation (Add):       " + sum.getValue());
		
		Binary orResult = Binary.or(binary1, binary2);
		System.out.println("2. Bitwise OR:            " + orResult.getValue());
		
		Binary andResult = Binary.and(binary1, binary2);
		System.out.println("3. Bitwise AND:           " + andResult.getValue());
		
		Binary multiplyResult = Binary.multiply(binary1, binary2);
		System.out.println("4. Multiplication:        " + multiplyResult.getValue());
		
		scanner.close();
    }
}
