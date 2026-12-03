public class Arrays {
    public static void main(String[] args) {
        //array creation

//        int [] arr= new int[5];
//        arr[0]=10;
//        arr[1]=20;
//        arr[2]=30;
//        arr[3]=40;
//        arr[4]=50;
//        for(int i=0; i<arr.length ; i++){
//            System.out.println(arr[i]);
//        }

//        //array initialization
//        int [] num={10,20,30,40,50};
//        num[0]=100;
//        for(int n:num){
//            System.out.println(n);
//        }
 //1. Finding Sum of Array Elements
        System.out.println("Finding Sum of Array Elements");
        int [] arr={10,20,30,40,50};
        int sum=0;
        for(int n: arr){
            sum+=n;
        }
        System.out.println("Sum of Array Elements = " + sum);

//2.Finding maximum and minimum element in an array
        int [] arr1={10,20,30,40,5,150,50};
        int max=arr1[0];
        int min =arr1[0];
        for(int n: arr1){
            if(n>max){
                max=n;
            }
            if(n<min){
                min=n;
            }
        }
        System.out.println("Maximum element in the array = " + max);
        System.out.println("Minimum element in the array = " + min);

        //3.Reverse an Array
        System.out.println("Reverse an Array");
        int [] arr2={10,20,30,40,50};
        for (int i= arr2.length-1; i>=0; i--){
            System.out.println(arr2[i]);
        };


        //Two-dimensional array
        System.out.println("Two-dimensional array");
        int [][] arr3={{1,2,3},
                {4,5,6},
                {7,8,9}};
        for(int i=0; i<arr3.length;i++){
            for (int j=0; j<arr3[i].length;j++){
                System.out.print(arr3[i][j] + " ");
            }
            System.out.println();
        }
    }

}
