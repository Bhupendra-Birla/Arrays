package com.kodewala.practice;

import java.util.Scanner;

public class SortZerosandOnes {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();

		int arr[] = new int[n];
		for (int i = 0; i < arr.length; i++) {
			arr[i] = sc.nextInt();
		}

		int res[]=SortZerosandOnes.sortZerosandOnes(arr);
		
		for(int i=0; i<res.length; i++) {
			
			System.out.print (res[i] + " ");
		}
		
	}

public static  int [] sortZerosandOnes(int arr[]){
	int i=0,j=arr.length-1;
	while(i<=j) {
	if(arr[i]==1 && arr[j]==0) {
		int temp = arr[i];
		arr[i] = arr[j];
		arr[j] = temp;
	}
	
	else if(arr[i]== 0) {
		i++;
		
	}
	else {
		j--;
	}
	
	}
	return arr;
	}

}
