/*
	Author:
	Date:
*/
import java.util.*;
import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Give me a sentence!");
		String sentence = sc.nextLine();
		String newString = "";
		for(int i = 0; i < sentence.length(); i++){
			String newString += sentence.substring(0,1);
			newString = newString.toUpperCase();
			sentence = sentence.substring((i+1),(i+2));
		}
	}
}
