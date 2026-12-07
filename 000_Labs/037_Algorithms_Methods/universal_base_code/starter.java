/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {
	public static void main(String args[]) {
		// Your code goes below here
	int [] arr = new int[100];
	for(int i=0; i<arr.length-1; i++){
	arr[i] = (int)(Math.random()*99+1);
	}
	toStringArray(arr);
	System.out.println("------------------------");
	System.out.println(getArrayAverage(arr));
	System.out.println("------------------------");	
	System.out.println(getArrayMax(arr));
	System.out.println("------------------------");
	System.out.println(getArrayMin(arr));
	System.out.println("------------------------");

		
	}

	public static void toStringArray(int [] a){
	for(int i=0; i<a.length-1; i++){
		System.out.println(a[i]);
	}
}

	public static int getArrayAverage(int [] a){
		int avg = 0;
		for(int i=0; i<a.length-2; i+=2){
			avg = (int)(a[i]+a[i+1]/a.length);
		}
		return avg;
	}

	public static int getArrayMax(int [] a){
		int max = a[0];
		for(int i=0; i<a.length-1; i++){
			if(a[i] >= a[i+1]){
			max = a[i+1];
			return max;
			}
			
		}
		return max;
	}

	public static int getArrayMin(int [] a){
		int min = a[0];
		for(int i=0; i<a.length-1; i++){
			if(a[i] <= a[i+1]){
			min = a[i+1];
			return min;
			}
			
		}
		return min;
	}
	}
