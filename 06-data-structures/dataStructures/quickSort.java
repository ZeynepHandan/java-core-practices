package dataStructures;

import java.util.Random;

public class quickSort {
	public static void main(String[] args) {
		int[] array = new int[4];
		Random r = new Random();
		for (int a = 0; a < array.length; a++) {
			array[a] = r.nextInt(100);
		}
		quicksort(array, 0, array.length - 1);
		System.out.println("sıralanmış dizi:");
		for (int i : array) {
			System.out.print(i + " ");
		}
	}

	public static void quicksort(int[] array, int first, int last) {
		if (first < last) {
			int pivotIndex = partition(array, first, last);

			quicksort(array, first, pivotIndex - 1);
			quicksort(array, pivotIndex + 1, last);

		}
	}

	public static int partition(int[] array, int first, int last) {
		Random rnd = new Random();
		int randomPivotIndex = first + rnd.nextInt(last - first + 1);
		int temp = array[randomPivotIndex];
		array[randomPivotIndex] = array[last];
		array[last] = temp;
		int pivot = array[last];
		int i = first - 1;
		for (int j = first; j < last; j++) {
			if (array[j] <= pivot) {
				i++;
				temp = array[i];
				array[i] = array[j];
				array[j] = temp;
			}
		}
		temp = array[i + 1];
		array[i + 1] = array[last];
		array[last] = temp;
		return i + 1;
	}
}
