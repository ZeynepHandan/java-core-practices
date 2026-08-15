package dataStructures;

import java.util.Random;

public class esitlikTesti {
	public static void main(String[] args) {
		int cogunlukdeger = 0;
		int toplam = 8 / 2;
		int[] array = new int[8];
		Random r = new Random();
		for (int a = 0; a < array.length; a++) {
			array[a] = r.nextInt(100);
		}
		System.out.print("dizi:");
		for (int i : array) {
			System.out.print(i + " ");
		}
		for (int j = 0; j < array.length - 1; j++) {
			int i = j + 1;
			if (array[j] == array[i]) {
				cogunlukdeger = cogunlukdeger + 1;
			}
		}
		if (cogunlukdeger > toplam) {
			System.out.println("cogunluk deger:" + cogunlukdeger);
		} else {
			System.out.println("\nfalse");
		}
	}
}
