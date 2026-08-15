package dataStructures;

import java.util.Random;

public class mergeSort {
	public static void main(String[] args) {
		int[] array = new int[4];
		Random r = new Random();
		for (int a = 0; a < array.length; a++) {
			array[a] = r.nextInt(100);
		}
		mergesort(array, 0, array.length - 1);
		System.out.println("Sıralanmış Dizi:");
		for (int i : array) {
			System.out.print(i + " ");
		}
	}

	public static void mergesort(int[] array, int first, int last) {
		if (first < last) {
			int mid = (first + last) / 2;

			mergesort(array, first, mid);
			mergesort(array, mid + 1, last);

			merge(array, first, mid, last);
		}
	}

	public static void merge(int[] array, int first, int mid, int last) {
		int[] leftArray = new int[mid - first + 1];
		int[] rightArray = new int[last - mid];

		System.arraycopy(array, first, leftArray, 0, leftArray.length);
		System.arraycopy(array, mid + 1, rightArray, 0, rightArray.length);

		int i = 0, j = 0;
		int k = first;

		while (i < leftArray.length && j < rightArray.length) {
			if (leftArray[i] <= rightArray[j]) {
				array[k++] = leftArray[i++];
			} else {
				array[k++] = rightArray[j++];
			}
		}
		while (i < leftArray.length) {
			array[k++] = leftArray[i++];
		}
		while (j < rightArray.length) {
			array[k++] = rightArray[j++];
		}
	}
}
