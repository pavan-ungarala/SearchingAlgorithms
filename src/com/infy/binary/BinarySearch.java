package com.infy.binary;

import java.util.Arrays;
import java.util.Scanner;

public class BinarySearch {
	
	public static int binarySearch(int[] sortedArr, int element) { //33
		int low = 0;
		int high = sortedArr.length-1;
		int mid = (low+high)/2;
		while(low <= high) {
			if(element > sortedArr[mid]) {
				low = mid+1; //4
				mid = (low+high)/2; //5
			}else if(element < sortedArr[mid]) {
				high = mid-1; //4
				mid = (low+high)/2; //4
			}else {
				return mid;
			}
		}
		return mid;
	}

	public static void main(String[] args) {
		int[] arr = {33,10,42,47,50,22,15,17};
		Scanner scan = new Scanner(System.in);
		System.out.println("Array before sort");
		for(int i: arr) {
			System.out.print(i+" ");
		}
		//sort the array
		arr = Arrays.stream(arr).sorted().toArray();
		System.out.println("\n Array after sorted");
		for(int i : arr) {
			System.out.print(i+" ");
		}
		System.out.print("\n Enter the element: ");
		int element = scan.nextInt();
		int index = binarySearch(arr, element);
		System.out.println("Element found at index :"+ index);
		System.out.println("Element at the index "+index+" is:"+arr[index]);
	}

}
