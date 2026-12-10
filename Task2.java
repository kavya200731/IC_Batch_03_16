public class Task2 {
    public static void main(String[] args) {
        int [] a = {1,3,5,2,2};

        //9.
        int totalsum = 0;
        for (int i : a) {
            totalsum = totalsum + i;
        }
        int leftsum = 0;
        for (int i = 0; i < a.length; i++) {
            int rightsum = totalsum-leftsum-a[i];
            if(leftsum == rightsum){
                System.out.println(i);
                break;
            }
            leftsum = leftsum+a[i];
        }

        //10.pivote index
        int pivote = -1;
        for (int i = 1; i < a.length-2; i++) {
            int lefts = 0;
            int rights = 0;
            pivote = i;
            for (int j = 0; j < a.length; j++) {
              if( j < pivote){
                lefts += a[j];
              } else if(j > pivote){
                rights += a[j];
              } 
            }
            if(lefts == rights){
                System.out.println(pivote);
                break;
            }
        }

        //11.
        int [] a1 = {1,2,2,3,4,5};
        for (int i = 0; i < a1.length; i++) {
            int total = 1;
            for (int j = 0; j < a1.length; j++) {
                if(i != j){
                    total = a1[j]*total;
                }
            }
            System.out.println("Porduct "+i+" : "+total);
        }

        //12.
        int [] arr = {1,2,3,4,5,6};
        int total = 0;
        for (int i : arr) {
            total = total +i;
        }
        int leftsu = 0;
        for (int i = 0; i < arr.length; i++) {
            int rightsu = total-leftsu-arr[i];
            System.out.println("Index : ");
            System.out.println(rightsu);
            System.out.println(leftsu);
            leftsu += arr[i];

        }
    }
}
