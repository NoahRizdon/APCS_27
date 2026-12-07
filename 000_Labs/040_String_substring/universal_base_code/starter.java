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
	System.out.println("Please enter a word: ");
	String response = sc.nextLine();
		
	for(int i=0; i<response.length()-1; i++){
		System.out.println(response.substring(i,i+1));
	}
System.out.println(response.substring(response.length()-1));
System.out.println("\n" +response);	
}

}
