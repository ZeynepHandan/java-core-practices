package dataStructures;

import java.util.Random;

public class quickSort2 {
	public static void main(String[] args) {
		int[] array = new int[320000];
		Random r = new Random();
		for (int a = 0; a < array.length; a++) {
			array[a] = r.nextInt(Integer.MAX_VALUE);
		}
		quicksort(array, 0, array.length - 1);

		System.out.println("Sıralanmış dizi:");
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
		int pivot = array[first]; // İlk elemanı pivot olarak seçiyoruz
		int i = first + 1; // i, pivot sonrasında başlar
		int j = last; // j, dizinin sonundan başlar

		while (i <= j) {
			// Sol tarafta pivotdan büyük bir değer bulana kadar i'yi artır
			while (i <= j && array[i] <= pivot) {
				i++;
			}
			// Sağ tarafta pivotdan küçük bir değer bulana kadar j'yi azalt
			while (i <= j && array[j] > pivot) {
				j--;
			}
			// Eğer i j'den küçükse, i ve j'deki elemanları değiştir
			if (i < j) {
				int temp = array[i];
				array[i] = array[j];
				array[j] = temp;
			}
		}
		// Pivotu doğru konumuna taşı
		int temp = array[first];
		array[first] = array[j];
		array[j] = temp;

		return j; // Yeni pivot konumunu döndürüyoruz
	}

}
