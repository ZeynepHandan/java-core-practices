package dataStructures;

import java.util.Random;

public class insertionSort {

	public static void insertionsort(int[] array) {
		for (int j = 1; j < array.length; j++) {
			int key = array[j];
			int i = j - 1;
			while (i >= 0 && array[i] > key) {
				array[i + 1] = array[i];
				i = i - 1;
			}
			array[i + 1] = key;
		}
	}

	public static void main(String[] args) {
		int[] array = new int[4];
		Random r = new Random();
		for (int a = 0; a < array.length; a++) {
			array[a] = r.nextInt(100);
		}
		insertionsort(array);

		System.out.println("siralanmis dizi:");
		for (int i : array) {
			System.out.print(i + " ");
		}
	}
}