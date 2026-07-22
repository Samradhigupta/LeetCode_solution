
import java.util.*;

public class TwoSum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of array: ");
        int n = sc.nextInt();
        int arr [] = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        for(int i = 0; i<arr.length;i++){

            for(int j = i ; j<arr.length;j++){
                if (arr[i]+arr[j]==9) {    
                    
                    System.out.println("the sum of two index are:");
                    System.out.println("[ "+ i +", "+ j+ " ]");
                    
                }
            }
        }
        sc.close();
    }
    
}
