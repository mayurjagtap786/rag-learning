public class MaximumSum {

    public static void main(String[] args) {
        int[] nums = {-5, -2, -8, -1, -3};
        int k = 2;

        int maxMum = 0, sum =0;

        for(int i=0; i<k;i++){
            maxMum+= nums[i];
        }
        System.out.println("Sum ="+ maxMum);
        // [2,1,5] = 8
        // [1,5,1] = 7
        // [5,1,3] = 9
        // [1,3,2] = 6
        sum = maxMum;
        for(int i=k; i<nums.length; i++){
            sum =  sum - nums[i-k] + nums[i];
            System.out.println("Sum ="+ sum);
            maxMum = Math.max(sum,maxMum);
        }
        System.out.println("Maximum Sum "+maxMum);
    }
}
