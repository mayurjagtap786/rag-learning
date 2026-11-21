package Day8;


// Java DSA – Day 8: Binary Search – Lower Bound & Search Insert Position
public class InsertAtPosition {

    public static void main(String[] args) {
        int[] nums = {1, 3, 5, 6};
        int target = 2;

        int index = insertAtPosition(nums,target);
        System.out.println(index);
    }

    public static int insertAtPosition(int[] nums, int target){
        int left=0, right=nums.length-1, ans = nums.length;

        while(left<=right){
            int mid = left+ (right-left)/2;

            if(nums[mid]>=target){
               ans = mid;
               right = mid -1;
            } else if(nums[mid] < target){
                left = mid +1;
            }
        }
        return ans;
    }
}
