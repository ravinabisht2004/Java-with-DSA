package First_Program.Linear_Search;

import java.util.Arrays;



public class searchin2DArray {

    public static void main(String[] args) {
      
        int [] [] arr = {
                        {1, 11, 12},
                        {15, 46, 85},
                        {17, 78, 96},
                        {16, 13}
        };

        int target = 46;
        int [] searchAns = search(arr, target);
        int maxValue = max(arr);

        System.out.println(Arrays.toString(searchAns));
        System.out.println((maxValue));

    };

    static int[] search (int [][] arr, int target){

        for (int i = 0; i < arr.length; i++) {

            for (int j = 0; j < arr[i].length; j++) {

                if (target == arr[i][j]) {

                    return new int[] {i, j};
                    
                    
                };


                
            };
            
        };

        return new int [] {-1, -1};

    };


    static int max (int [][] arr){

        int  max = Integer.MIN_VALUE;

        for (int [] ints : arr) {

            for (int anInt : ints) { 

                if (anInt > max) {

                    max = anInt;
                    
                    
                    
                };


                
            };
            
        };

        return max;

    };

    
};
