/*
 *	Author:  Armand Vartanian
 *  Date: 	11/20/2026
*/

import pkg.*;
import java.util.*;

class starter {
	public static void main(String args[]) {
		Wizard[] x = new Wizard[100];
		Warrior[] y = new Warrior[100];
		for(int i = 0; i < x.length; i++){
			x[i] = new Wizard("Wizard" + i);
			y[i] = new Warrior("Warrior" + i);
		}
		int deadwarriors = 0;
		int deadWizards = 0;
		while (deadwarriors < 100 && deadWizards < 100){
			x[deadWizards].attack(y[deadwarriors]);

			if(y[deadwarriors].isDead()){
				deadwarriors++;
			} else {
				y[deadwarriors].attack(x[deadWizards]);
			}
			if (x[deadWizards].isDead()){
				deadWizards++;
			}
		}
		if(deadWizards == 100){
			System.out.println("The Wizards Lost The War and the Warriors had " + (y.length - deadwarriors) + "left");
		} else if (deadwarriors == 100){
			System.out.println("The Wizards Won The War and had " + (x.length - deadWizards) + "left");
		}

	}
}
