package com.kodewala.practicearray1;

import java.util.Scanner;

public class ForEachLoop {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the No::");
		int n = sc.nextInt();
		
		int arr[] = new int [n];
		
		for(int i=0; i<arr.length; i++) {
			arr[i] = sc.nextInt();
		}
		
		ForEachLoop.traverseForEachLoop(arr);
	}
	
	public static void traverseForEachLoop(int arr[]){
		    //element        //name of the array
		for( int x: arr) {
			System.out.print(x + " ");
		}
	}
}
