package First_Program.Linear_Search;

public class maxWealth {

    public static void main(String[] args) {

        int [][] arr = {
                        {1,2,4},
                        {18, 23, 89},
                        {67, 89, 78}
        };

        System.out.println(maxWealth(arr));
        
    };

    static int maxWealth (int [][] accounts){
        int ans = Integer.MIN_VALUE;
        for(int person = 0; person < accounts.length; person++){
            int sum = 0; 
            for(int account = 0; account < accounts[person].length; account++){

                sum += accounts[person][account];

            };

            if (sum > ans) {
                ans = sum;
            };
        };

        return ans;

    };


    
};
