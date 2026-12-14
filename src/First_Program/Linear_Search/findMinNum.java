package First_Program.Linear_Search;

public class findMinNum {

    public static void main(String[] args) {

        int arr [] = {1, 2, 3, -8, 5, 6};

        System.out.println(minNumber(arr));


        
    };

    static int minNumber( int[] arr){

       int ans = arr[0];

         if (arr.length == 0) {

                return -1;
                
        };

        for(int i = 0; i < arr.length; i++){

           

           if(arr[i] < ans){
            
            ans = arr[i];

           };
        };

        return ans;
    };
    
};
