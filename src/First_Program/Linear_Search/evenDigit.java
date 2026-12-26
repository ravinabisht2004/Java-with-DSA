package First_Program.Linear_Search;

public class evenDigit {

    public static void main(String[] args) {

        int [] array = {1, 200, 50, 6, 8, 95, 8564};

        System.out.println(findNumbers(array));
        
      
        
    };
    
    static int findNumbers(int[] nums){

        int count = 0;
        for(int num : nums){

            if(even(num)){

                count++;

            };

        };

        return  count;
        
    };

    static boolean even(int num){
        int numofDigits = digit2(num);

        return numofDigits % 2 == 0;
    };

    //Second way of digit count

    static  int  digit2(int num){

        if(num < 0){
            num = num * -1;
        };

        return (int)(Math.log10(num)) + 1;

    };

    static int digits (int num){

        if(num < 0){

            num = num * -1;

        };

        if (num == 0){

            return 1;

        };

        int count = 0; 

        while (num > 0) {

            count++;
            num = num/10;
            
        };

        return count;

    };
};


