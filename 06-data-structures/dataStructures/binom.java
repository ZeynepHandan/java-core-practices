package dataStructures;

import java.util.Scanner;

public class binom {
	public static int binomialCoeff(int n, int k) {
		int[] C = new int[k + 1];
		C[0] = 1;

		for (int i = 1; i <= n; i++) {
			for (int j = Math.min(i, k); j > 0; j--) {
				C[j] = C[j] + C[j - 1];
			}
		}

		return C[k];
	}

	public static void main(String[] args) {
		int N;
		int k;
		Scanner input = new Scanner(System.in);
		System.out.print("lütfen bir N değeri giriniz:");
		N = input.nextInt();
		System.out.print("lütfen bir k değeri giriniz:");
		k = input.nextInt();
		System.out.println("C(" + N + ", " + k + ") = " + binomialCoeff(N, k));

		input.close();
	}

}
