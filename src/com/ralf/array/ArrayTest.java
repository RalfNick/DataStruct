package com.ralf.array;

import java.util.*;

public class ArrayTest {

    public int[][] merge(int[][] intervals) {
        List<int[]> res = new ArrayList<>();
        if (intervals == null || intervals.length < 1) {
            return res.toArray(new int[0][]);
        }
        // 先排序，按照区间起始位置排序
        Arrays.sort(intervals, new Comparator<int[]>() {
            @Override
            public int compare(int[] o1, int[] o2) {
                return o1[0] - o2[0];
            }
        });

        for (int[] interval : intervals) {
            int size = res.size();
            if (size == 0 || res.get(size - 1)[1] < interval[0]) {
                res.add(new int[]{interval[0], interval[1]});
            } else {
                res.get(size - 1)[1] = Math.max(res.get(size - 1)[1], interval[1]);
            }
        }
        return res.toArray(new int[res.size()][]);
    }

    public List<Integer> majorityElement(int[] nums) {
        List<Integer> res = new ArrayList<>();
        if (nums == null || nums.length < 1) {
            return res;
        }
        int a, b;
        a = b = nums[0];
        int count1 = 0;
        int count2 = 0;
        for (int num : nums) {
            if (num == a) {
                count1++;
                continue;
            }
            if (num == b) {
                count2++;
                continue;
            }
            if (count1 == 0) {
                a = num;
                count1 = 1;
                continue;
            }
            if (count2 == 0) {
                b = num;
                count2 = 1;
                continue;
            }
            count1--;
            count2--;
        }
        count1 = 0;
        count2 = 0;
        for (int num : nums) {
            if (num == a) {
                count1++;
            } else if (num == b) {
                count2++;
            }
        }
        if (count1 > nums.length / 3) {
            res.add(a);
        }
        if (count2 > nums.length / 3) {
            res.add(b);
        }
        return res;
    }

    public void sortColors(int[] nums) {
        if (nums == null || nums.length < 2) {
            return;
        }
        int i = 0;
        int j = nums.length - 1;
        int cur = 0;
        while (cur <= j) {
            if (nums[cur] == 0) {
                swap(nums, i, cur);
                i++;
                cur++;
            } else if (nums[cur] == 2) {
                swap(nums, j, cur);
                j--;
            } else {
                cur++;
            }
        }
    }

    private void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }

    public int[] sortArray(int[] nums) {
        if (nums == null || nums.length < 2) {
            return nums;
        }
        int[] temp = new int[nums.length];
        mergeSort(nums, 0, nums.length - 1, temp);
        return nums;
    }

    private void mergeSort(int[] nums, int l, int r, int[] temp) {
        if (l >= r) {
            return;
        }
        int mid = l + (r - l) / 2;
        mergeSort(nums, l, mid, temp);
        mergeSort(nums, mid + 1, r, temp);
        if (nums[mid] <= nums[mid + 1]) {
            return;
        }
        merge(nums, l, mid, r, temp);
    }

    private void merge(int[] nums, int l, int mid, int r, int[] temp) {
        for (int i = l; i <= r; i++) {
            temp[i] = nums[i];
        }
        int i = l;
        int j = mid + 1;
        for (int k = l; k <= r; k++) {
            if (i > mid) {
                nums[k] = temp[j++];
            } else if (j > r) {
                nums[k] = temp[i++];
            } else if (temp[i] <= temp[j]) {
                nums[k] = temp[i++];
            } else {
                nums[k] = temp[j++];
            }
        }
    }

    public int maxArea(int[] height) {
        if (height == null || height.length < 2) {
            return 0;
        }
        int max = 0;
        int i = 0;
        int j = height.length - 1;
        while (i < j) {
            int w = j - i;
            int h = height[i] < height[j] ? height[i++] : height[j--];
            max = Math.max(max, w * h);
        }
        return max;
    }

    public int longestConsecutive(int[] nums) {
        if (nums == null || nums.length < 1) {
            return 0;
        }
        Set<Integer> set = new HashSet<>();
        for (int num : nums) {
            set.add(num);
        }
        int max = 0;
        for (int num : nums) {
            if (set.contains(num - 1)) {
                continue;
            }
            int cur = num;
            int curMax = 1;
            while (set.contains(cur + 1)) {
                cur++;
                curMax++;
            }
            max = Math.max(max, curMax);
        }
        return max;
    }

    public int findDuplicate(int[] nums) {
        if (nums == null || nums.length < 2) {
            return -1;
        }
        int slow = nums[0];
        int fast = nums[nums[0]];
        while (slow != fast) {
            slow = nums[slow];
            fast = nums[nums[fast]];
        }
        fast = 0;
        while (slow != fast) {
            slow = nums[slow];
            fast = nums[fast];
        }
        return slow;
    }

    public int canCompleteCircuit(int[] gas, int[] cost) {
        if (gas == null || cost == null || gas.length < 1 || cost.length < 1) {
            return -1;
        }
        int total = 0;
        int cur = 0;
        int start = 0;
        for (int i = 0; i < gas.length; i++) {
            total += gas[i] - cost[i];
            cur += gas[i] - cost[i];
            if (cur < 0) {
                start = i + 1;
                cur = 0;
            }
        }
        return total >= 0 ? start : -1;
    }

    public void rotate(int[] nums, int k) {
        if (nums == null || nums.length < 2) {
            return;
        }
        k = k % nums.length;
        reverse(nums, 0, nums.length - 1);
        reverse(nums, 0, k - 1);
        reverse(nums, k, nums.length - 1);
    }

    private void reverse(int[] nums, int l, int r) {
        while (l < r) {
            swap(nums, l++, r--);
        }
    }

    public boolean canJump(int[] nums) {
        if (nums == null || nums.length < 2) {
            return true;
        }
        int max = 0;
        for (int i = 0; i < nums.length; i++) {
            if (i > max) {
                return false;
            }
            max = Math.max(max, i + nums[i]);
        }
        return true;
    }

    public boolean canThreePartsEqualSum(int[] arr) {
        if (arr == null || arr.length < 3) {
            return false;
        }
        int sum = 0;
        for (int num : arr) {
            sum += num;
        }
        if (sum % 3 != 0) {
            return false;
        }
        int target = sum / 3;
        int cur = 0;
        int index = 0;
        for (int i = 0; i < arr.length; i++) {
            cur += arr[i];
            index = i;
            if (cur == target) {
                break;
            }
        }
        if (cur != target) {
            return false;
        }
        if (index >= arr.length - 2) {
            return false;
        }
        cur = 0;
        for (int i = index + 1; i < arr.length; i++) {
            cur += arr[i];
            if (cur == target) {
                return i < arr.length - 1;
            }
        }
        return false;
    }

    public int[] twoSum(int[] numbers, int target) {
        if (numbers == null || numbers.length < 2) {
            return new int[0];
        }
        int l = 0;
        int r = numbers.length - 1;
        while (l < r) {
            int sum = numbers[l] + numbers[r];
            if (sum == target) {
                return new int[]{l + 1, r + 1};
            } else if (sum < target) {
                l++;
            } else {
                r--;
            }
        }
        return new int[0];
    }

    public void moveZeroes(int[] nums) {

        if (nums == null || nums.length < 2) {
            return;
        }
        int l = 0;
        int r = 0;
        while (r < nums.length) {
            if (nums[r] != 0) {
                swap(nums, l++, r);
            }
            r++;
        }
    }

    public void rotate(int[][] matrix) {
        if (matrix == null || matrix.length < 2) {
            return;
        }
        int n = matrix.length;
        for (int i = 0; i < n / 2; i++) {
            for (int j = 0; j < (n + 1) / 2; j++) {
                int temp = matrix[i][j];
                matrix[i][j] = matrix[j][i];
                matrix[j][i] = temp;
            }
        }
        for (int[] ints : matrix) {
            reverse(ints, 0, n - 1);
        }
    }

    public List<Integer> spiralOrder(int[][] matrix) {
        List<Integer> list = new ArrayList<>();
        if (matrix == null || matrix.length < 1 || matrix[0].length < 1) {
            return list;
        }
        int u = 0;
        int d = matrix.length - 1;
        int l = 0;
        int r = matrix[0].length - 1;
        while (true) {
            for (int i = l; i <= r; i++) list.add(matrix[u][i]);
            if (++u > d) break;
            for (int i = u; i <= d; i++) list.add(matrix[i][r]);
            if (--r < l) break;
            for (int i = r; i >= l; i--) list.add(matrix[d][i]);
            if (--d < u) break;
            for (int i = d; i >= u; i--) list.add(matrix[i][l]);
            if (++l > r) break;
        }
        return list;
    }

    public int subarraySum(int[] nums, int k) {
        if (nums == null || nums.length < 1) {
            return 0;
        }
        Map<Integer, Integer> map = new HashMap<>();
        map.put(0, 1);
        int pre = 0;
        int res = 0;
        for (int num : nums) {
            pre += num;
            if (map.containsKey(pre - k)) {
                res += map.get(pre - k);
            }
            map.put(pre, map.getOrDefault(pre, 0) + 1);
        }
        return res;
    }

    public int minSubArrayLen(int target, int[] nums) {
        if (nums == null || nums.length < 1) {
            return 0;
        }
        int len = nums.length;
        int[] sums = new int[len + 1];
        for (int i = 1; i <= len; i++) {
            sums[i] = sums[i - 1] + nums[i - 1];
        }
        int res = Integer.MAX_VALUE;
        for (int i = 1; i <= len; i++) {
            int temp = target + sums[i - 1];
            int index = Arrays.binarySearch(sums, temp);
            if (index < 0) {
                index = -index - 1;
            }
            if (index <= len) {
                res = Math.min(res, index - i + 1);
            }
        }
        return res == Integer.MAX_VALUE ? -1 : res;
    }
}
