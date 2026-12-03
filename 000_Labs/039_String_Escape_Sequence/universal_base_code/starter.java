/*
 *	Author:  Armand Vartanian
 *  Date: 11/20/2026
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {
	public static void main(String args[]) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Say something sassy or a pet peeve");
		String ans = sc.nextLine();

		int x = (int)((Math.random()*4)+1);
		if (x == 1){
			System.out.println("Did you really just say: \n \"" + ans + "\"");
		} else if (x == 2){
			System.out.println("You're Kinda weird for saying \t \"" + ans + "\"");
		} else if ( x == 3){
			System.out.println("Why Would you say \\\\\\ \n \"" + ans + "\"" + "\n thats kinda weird I cant lie");
		} else {
			System.out.println("I hope you didn't just say \n \"" + ans + "\n \n \n ur mean");
		}

		
	}
}
