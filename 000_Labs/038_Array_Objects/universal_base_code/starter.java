/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.*;

class starter {
	public static void main(String args[]) {
	Warrior[] war = new Warrior[100];
		for(int i = 0; i < war.length; i++){
			war[i] = new Warrior();
		}

		Wizard[] wiz = new Wizard[100];
		for(int i = 0; i < wiz.length; i++){
			wiz[i] = new Wizard();
		}
		int a = 99;
		int b = 99;
		while(a >= 0 && b >= 0){
			war[a].attack(wiz[b]);
			if(wiz[b].getHealth() <= 0){
				b--;
			}
			else{
				wiz[b].attack(war[a]);
				if(war[a].getHealth() <= 0){
					a--;
				}
			}
		}
		if(a >= 0){
			System.out.println("Warriors win with " + (a+1) + " warriors left!");
		}
		else{
			System.out.println("Wizards win with " + (b+1) + " wizards left!");
		}
}
}


