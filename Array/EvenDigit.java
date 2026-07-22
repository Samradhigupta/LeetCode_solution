public class EvenDigit {
    public static void main(String[] args) {
        int[] nums = {12, 345, 2, 6, 7896};
        int result = findNumber(nums);
        System.out.println("Count of numbers with even number of digits: " + result);

    }    
    static int findNumber(int[] nums){
        int count = 0;
        for(int num:nums){
            if(even(num)){
                count++;
            }
        }
        return count;   
    }
    static boolean even(int num){
        int numberOfDigits = digits(num);
        return numberOfDigits % 2 == 0;
    }
    static int digits(int num){
        if(num<0){
            num = num * -1;
        }
        return (int)(Math.log10(num)) + 1;
    }
}
