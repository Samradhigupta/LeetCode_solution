public class EvenDigit {
    public static void main(String[] args) {
        int[] arr = {12, 345, 2, 6, 7896};

        System.out.println("Array elements with even number of digits:");
        for (int num : arr) {
            if (hasEvenNumberOfDigits(num)) {
                System.out.print(num + " ");
            }
        }
    }

    private static boolean hasEvenNumberOfDigits(int num) {
        int count = 0;
        while (num != 0) {
            num /= 10;
            count++;
        }
        return count % 2 == 0;
    }
    
}
