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
		
		System.out.print("Say something sassy: " + "\n");
		String r = sc.nextLine();
		
		String a = "You said: ";
		System.out.println(a + "\"" + r + "\"");
		
	}
}
