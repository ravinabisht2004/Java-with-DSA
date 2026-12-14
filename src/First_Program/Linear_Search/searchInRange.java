package First_Program.Linear_Search;

public class searchInRange {

    public static void main(String[] args) {

        int [] arr = {3, 2, 2, 4, 5};
        int target = 3; 

        int searchIndex =  srchinRange(arr, target, 1, 4);


        System.out.println(searchIndex);



      
        
        
    };

    static int srchinRange( int [] arr, int target, int start, int end){

        for(int i = start; i <= end; i++){

            if (arr.length == 0) {
                
                return -1;

            };

            int value = arr[i];

            if (value == target) {

                return i;
                
            };

        };

        return -1;

    };
    
};
