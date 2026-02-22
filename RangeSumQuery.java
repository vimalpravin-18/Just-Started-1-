public class RangeSumQuery {
    public static void main(String[] args) {
        int[] arr = {1,3,5,7,9};
        int[][] first = {
            {0,3},
            {1,4},
            {3,4}
        };

        int n = arr.length;
        int[] prefix = new int[n];

        prefix[0] = arr[0];
        for(int i=1; i<n; i++) {
            prefix[i] = prefix[i-1] + arr[i];
        }

        for(int[] q : first) {
            int l = q[0];
            int r = q[1];

            int sum;
            if(l == 0) {
                sum = prefix[r];
            } else {
                sum = prefix[r] - prefix[l-1];
            }
            System.out.println(sum);
        }       
    }
}