/*
 *	Author:  Armand Vartanian
 *  Date:  12/03/26
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.println("give full name now!");
		String ans = sc.nextLine();
		int s = ans.indexOf(" ");
		System.out.println(ans.substring(s + 1));

		
	}
}
