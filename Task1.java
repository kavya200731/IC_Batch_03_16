public class Task1 {
    public static void main(String[] args) {
        int a [] = {10,20,30,40,50};

        //1.
        int [] presum = new int[a.length];
        presum[0] = a[0];
        for (int i = 1; i < presum.length; i++) {
            presum[i] = presum[i-1] +a[i];
        }
        for (int i = 0; i < presum.length; i++) {
            System.out.println(presum[i]);
        }//O(n)

        System.out.println();
        //2.
        int [] sufsum = new int[a.length];
        sufsum[sufsum.length-1] = a[a.length-1];
        for (int i = sufsum.length-2; i >= 0; i--) {
            sufsum[i] = sufsum[i+1] + a[i];
        }
        for (int i = 0; i < sufsum.length; i++) {
            System.out.println(sufsum[i]);
        }//O(n)

        //3.
        System.out.println();
        int k = 3;
        int [] kpresum = new int[k];
        kpresum[0] = a[0];
        for (int i = 1; i < kpresum.length; i++) {
            kpresum[i] = kpresum[i-1]+a[i];
        }
        for (int i = 0; i < kpresum.length; i++) {
            System.out.println(kpresum[i]);
        }

        //4.
        System.out.println();
        int size = 3;
        int [] ksufsum = new int[size];
        ksufsum[ksufsum.length-1] = a[a.length-1];
        for (int i = sufsum.length-2; i >= 0; i--) {
            sufsum[i] = sufsum[i+1] + a[i];
        }
    }
}
