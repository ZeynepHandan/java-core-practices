package dataStructures;

import java.util.Scanner;

public class BinarySearchRotated {
	private static int searchRotatedArray(int[] nums, int target) {
		int left = 0, right = nums.length - 1;

		while (left <= right) {
			int mid = (left + right) / 2;

			if (nums[mid] == target) {
				return mid;
			}

			if (nums[left] <= nums[mid]) {
				if (nums[left] <= target && target < nums[mid]) {
					right = mid - 1;
				} else {
					left = mid + 1;
				}
			} else {
				if (nums[mid] < target && target <= nums[right]) {
					left = mid + 1;
				} else {
					right = mid - 1;
				}
			}
		}

		return -1;
	}

	public static void main(String[] args) {
		int[] array = { 4, 5, 6, 7, 0, 1, 2 };
		Scanner input = new Scanner(System.in);

		System.out.println("Enter element to be searched:");
		int element = input.nextInt();
		int result = searchRotatedArray(array, element);

		if (result == -1) {
			System.out.println("Not found");
		} else {
			System.out.println("Element found at index " + result);
		}

		input.close();
	}
}
