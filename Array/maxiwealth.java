public class maxiwealth {
    public static void main(String[] args) {
        int[][] accounts = {{1,2,3},{3,2,1}};
        maxiwealth obj = new maxiwealth();
        int result = obj.maximumWealth(accounts);
        System.out.println("Maximum wealth: " + result);
      
    }

     public int maximumWealth(int[][] accounts) {
        int max = 0;
        for(int person = 0;person<accounts.length;person++){
            int sum = 0;
            for(int account = 0;account<accounts[person].length;account++){
                sum += accounts[person][account];
            }
            if(sum>max){
                max = sum;
            }
        }
        return max;
    }
    
}
