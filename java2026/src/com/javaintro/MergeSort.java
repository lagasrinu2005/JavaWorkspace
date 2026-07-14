package com.javaintro;

import java.util.Arrays;

public class MergeSort {

	public static void main(String[] args) {
		int[]arr= {6,5,4,3};
		System.out.println("Before Sorting:"+Arrays.toString(arr));
		divide(arr);
		System.out.println("After Sorting:"+Arrays.toString(arr));

	}

	private static void divide(int[] arr) {
		if(arr.length<=1) {
			return;
		}
		int[]left=new int[arr.length/2];
		int[]right=new int[arr.length-left.length];
		int i;
		for(i=0;i<left.length;i++) {
			left[i]=arr[i];
		}
		for(int j=0;j<right.length;j++) {
			right[j]=arr[i++];
		}
		divide(left);
		divide(right);
		merge(left,right,arr);
		
	}
	public static void merge(int[]l,int[]r,int[]arr) {
		int i=0;
		int j=0;
		int k=0;
		while(i<l.length &&j<r.length){
			if(l[i]<r[j]) {
				arr[k++]=l[i++];
			}else {
				arr[k++]=r[j++];
			}
		}
		while(i<l.length) {
			arr[k++]=l[i++];
		}
		while(j<r.length) {
			arr[k++]=r[j++];
		}
	}

}
