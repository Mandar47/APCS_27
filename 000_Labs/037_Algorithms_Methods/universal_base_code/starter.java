/*
 *	Author:  Armand Vartanian
 *  Date: 11/20/2026
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {
	public static void main(String args[]) {
		// Your code goes below here
		int [] wasd = new int[100];
		for(int i = 0; i < wasd.length; i++){
			wasd[i] = (int)((Math.random()*100) + 1);
		}
		toStringArray(wasd);
		System.out.println("The average is: " + getArrayAverage(wasd));
		System.out.println("The Max Value of this array is: " + getArrayMax(wasd));
		System.out.println("The minimum value of this array is: " + getArrayMin(wasd));


		
	}
	public static void toStringArray(int[] x){
		for(int i = 0; i < x.length; i++){
			System.out.println("The number at index " + i + " is: " + x[i]);
		}
	}
	public static int getArrayAverage(int[] x){
		int avg = 0;
		for(int i = 0; i < x.length; i++){
			avg += x[i];
		}
		return avg/x.length;
	}
	public static int getArrayMax(int[] x){
		int y = Integer.MIN_VALUE;
		for(int i = 0; i < x.length; i ++){
			if(x[i] > y){
				y = x[i];
			}
		}
		return y;
	}
	public static int getArrayMin(int[] x){
		int y = Integer.MAX_VALUE;
		for(int i = 0; i < x.length; i ++){
			if(x[i] < y){
				y = x[i];
			}
		}
		return y;
	}
}
