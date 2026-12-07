/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Input your full name please: ");
		String fullName = sc.nextLine();

		int i = fullName.indexOf(" ");
		System.out.println("Your last name is: " + fullName.substring(i+1));
	}
}
