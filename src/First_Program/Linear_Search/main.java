package First_Program.Linear_Search;

public class main {

    public static void main(String[] args) {
        
        int arr[] = {12, 34, 45, 67, 100, 78, 90, 34, 56};
        int target = 100;

        int ans = LinearSearch(arr,target);
        System.out.println("Index No." + ans);
    };

    static int LinearSearch(int [] arr, int target){

    if (arr.length == 0) {
        return -1;        
    }

    for(int index = 0; index < arr.length; index++){

        int element = arr[index];

        if (target == element){
            return index;
        };

        
        
    }

    return -1;



};

   
};

