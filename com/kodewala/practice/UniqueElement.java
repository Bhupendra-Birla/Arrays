package com.kodewala.practice;

import java.util.Scanner;

public class UniqueElement {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();

		int arr[] = new int[n];
		for (int i = 0; i < arr.length; i++) {
			arr[i] = sc.nextInt();
		}
		System.out.println(UniqueElement.printUniqueElment(arr));
		
		
	}
	
	public static int printUniqueElment(int arr[]){
		int xor=0;
		for(int i :arr) {
			xor = xor ^ i;
		}
		
		
	return xor;	
	}

}
