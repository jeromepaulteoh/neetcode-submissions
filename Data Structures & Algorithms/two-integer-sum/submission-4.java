class Solution {
    public int[] twoSum(int[] nums, int target) {
        int i = 0;
        int j = nums.length - 1;
        List<int[]> numbers = new ArrayList<>();
        for (int g = 0; g < nums.length; ++g) {
            numbers.add(new int[] {nums[g], g});
        }
        Collections.sort(numbers, Comparator.comparingInt(a -> a[0]));

        while (i < j) {
            int v = numbers.get(i)[0] + numbers.get(j)[0];
            if (v == target) {
                int min = Math.min(numbers.get(i)[1], numbers.get(j)[1]);
                int max = Math.max(numbers.get(i)[1], numbers.get(j)[1]);
                return new int[] {min, max};
            }
            if (v > target) {
                j--;
            }
            else {
                i++;
            }

        }
        return new int[] {i,j};
    }
}
