public class missingNumber {
    public static void main(String[] args) {
        int[] nums = {1, 2, 3, 5};
        int n = nums.length;

        for (int i = 1; i <= 5; i++) {   // range should be correct
            boolean isPresent = false;   // reset every time

            for (int j = 0; j < n; j++) {
                if (i == nums[j]) {
                    isPresent = true;
                    break;
                }
            }

            if (!isPresent) {
                System.out.println(i);
            }
        }
    }
}