import java.util.*;

class Solution {
    public List<Integer> countSmaller(int[] nums) {
        int n = nums.length;
        int[] count = new int[n];
        int[] index = new int[n];
        int[] temp = new int[n];

        for (int i = 0; i < n; i++) {
            index[i] = i;
        }

        mergeSort(nums, index, temp, count, 0, n - 1);

        List<Integer> result = new ArrayList<>();
        for (int c : count) {
            result.add(c);
        }
        return result;
    }

    private void mergeSort(int[] nums, int[] index,
                           int[] temp, int[] count,
                           int low, int high) {
        if (low >= high) return;

        int mid = low + (high - low) / 2;

        mergeSort(nums, index, temp, count, low, mid);
        mergeSort(nums, index, temp, count, mid + 1, high);

        int i = low, j = mid + 1, k = low;
        int smaller = 0;

        while (i <= mid && j <= high) {
            if (nums[index[j]] < nums[index[i]]) {
                temp[k++] = index[j++];
                smaller++;
            } else {
                count[index[i]] += smaller;
                temp[k++] = index[i++];
            }
        }

        while (i <= mid) {
            count[index[i]] += smaller;
            temp[k++] = index[i++];
        }

        while (j <= high) {
            temp[k++] = index[j++];
        }

        for (int p = low; p <= high; p++) {
            index[p] = temp[p];
        }
    }
}