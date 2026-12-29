package com.Demo;

public class MyDynamicArray {
	private int[] arr;
	private int size;
	

	public MyDynamicArray(int x) {
		arr = new int[5]; // initial capacity
		size = 0;
	}

	public void add(int data) {

		if (size == arr.length) {
			System.out.println("Array is full, increasing capacity from " + arr.length + " to " + (arr.length * 2));

			// New array with double capacity
			int[] newArr = new int[arr.length * 2];

			// copy the data
			for (int i = 0; i < size; i++) {
				newArr[i] = arr[i];
			}

			// changing the reference
			arr = newArr;
		}

		// adding the data
		arr[size++] = data;

	}

	public void remove(int index) {

		if (index >= size || index < 0) {
			throw new IndexOutOfBoundsException("Index out of bound");
		}

		for (int i = index; i < size - 1; i++) {
			arr[i] = arr[i + 1];
		}

		size--;
	}

	public int get(int index) {
		if (index >= size || index < 0) {
			throw new IndexOutOfBoundsException("Index out of bound");
		}

		return arr[index];
	}

	public int size() {
		return size;
	}

	public int capacity() {
		return arr.length;
	}

	public void clear() {
		size = 0;
	}

	public boolean isEmpty() {
		return size == 0;
	}

	public void display() {
		for (int i = 0; i < size; i++) {
			System.out.print(arr[i] + " ");
		}
		System.out.println();
	}

}
