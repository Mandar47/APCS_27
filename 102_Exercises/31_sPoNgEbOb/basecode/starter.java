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
		String word = "";
		for(int i = 0; sentence.indexOf(" ") > -1; i++){
			int num = sentence.indexOf(" ");
			 word = sentence.substring(0, num);
			for(int f = 0; f < word.length(); f++){
				String letter = word.substring(f,(f+1));
				if(f%2 == 0){
					letter = letter.toLowerCase();
					newString += letter;
				} else {
					letter = letter.toUpperCase();
					newString += letter;
				}
			}
			sentence = sentence.substring(num + 1);
			newString += " ";
		}
		for(int x = 0; x < sentence.length(); x++){
				String letter = sentence.substring(x,(x+1));
				if(x%2 == 0){
					letter = letter.toLowerCase();
					newString += letter;
				} else {
					letter = letter.toUpperCase();
					newString += letter;
				}
			}

		System.out.println(newString);
	}
}
