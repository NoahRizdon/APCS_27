import java.util.*;
import java.io.*;

class starter {
	public static void main(String args[]) throws Exception {
		//Creating File instance to reference text file in Java
        File text = new File("./passwords.txt");			// This file must be in the same folder as your java/class files.
     
        //Creating Scanner instance to read File in Java
        Scanner numLines = new Scanner(text);			// Scanner for counting number of lines
        Scanner sc = new Scanner(text);					// New Scanner for taking in the lines.
     
	 	// Count number of lines in text file.
		int count = 0; 
        while(numLines.hasNextLine()){		//Checks if there's a nextLine, breaks if none found.
			numLines.nextLine();
            count++;
        }  
		
		String [] passwords = new String[count];		// This is the array you will be using.

        //Reading each line of the file using Scanner class
		int i = 0;
        while(sc.hasNextLine()){		//Checks if there's a nextLine, breaks if none found.
            String line = sc.nextLine();
            passwords[i] = line;
			i++;
        }  

		/* ----------------------------------------------------------------------------------------- */
		// Start here, use the array passwords
int levelOneCt = 0;
    int levelTwoCt = 0;
    int levelThreeCt = 0;
    for(int ct = 0;ct<passwords.length;ct++){
        int levelOne = 0;
       int levelTwo = 0;
       int levelThree = 0;
       if(passwords[ct].length()>=8){
        levelOne = 1;
        levelOneCt++;
       }
       
		if(passwords[ct].contains("!")){
        levelTwo = 1;
        levelTwoCt++;
        }
       else if(passwords[ct].contains("@")){
        levelTwo = 1;
        levelTwoCt++;
        }
        else if(passwords[ct].contains("#")){
         levelTwo = 1;
         levelTwoCt++;  

        }
       else if(passwords[ct].contains("$")){
          levelTwo = 1;
          levelTwoCt++; 

        }
       else if(passwords[ct].contains("%")){
           levelTwo = 1; 
           levelTwoCt++;

        }
         else if(passwords[ct].contains("^")){
          levelTwo = 1;  
          levelTwoCt++;

        }
        else if(passwords[ct].contains("&")){
           levelTwo = 1; 
           levelTwoCt++;

        }
        else if(passwords[ct].contains("*")){
           levelTwo = 1; 
           levelTwoCt++;
        
        }
    if(levelOne == 1 && levelTwo == 1){
        levelOneCt--;
        levelTwoCt--;
        levelThreeCt++;
    }
    if(ct == passwords.length-1){
    System.out.println("Level One's: " + levelOneCt);
    System.out.println("Level Two's: " + levelTwoCt);
    System.out.println("Level Threes's: " + levelThreeCt);
    System.out.println("No Level: " + (passwords.length-levelOneCt-levelTwoCt-levelThreeCt));
    }
	}
   
    }
}
