package com.infy.linear;

import java.util.Scanner;

public class LinearSearch {
	
	public static int linearSearch(int[] arr, int element) {
		int index = -1;
		int size = arr.length;
		for(int i = 0; i<size; i++) {
			if(element == arr[i]) {
				return i;
			}
		}
		return index;
	}
	
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		int[] arr = {33,21,10,26,78,99,11,15,29,34,27,18};
		System.out.print("Enter any element: ");
		int element = scan.nextInt();
		int index = linearSearch(arr,element);
		if(index > -1) {
			System.out.println("Element found at index "+index);
			System.out.println("Element: "+arr[index]);
		}else {
			System.out.println("Element not found");
		}
		
	}

}
