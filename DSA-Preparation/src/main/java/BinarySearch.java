public class BinarySearch {

    public static void main(String[] args) {
        int[] nums = {1, 3, 5,7,7, 9, 11, 13, 15,16,16};
        int target = 16;
        //int index = binarySearch(nums,target);
        //int index = firstOccurancesInBinarySearch(nums,target);
        int index = lastOccurancesInBinarySearch(nums,target);
        System.out.println(index);
    }

    public static int binarySearch(int[] nums, int target){
        int left=0, right = nums.length-1;

        while(left<=right) {
            int mid = left +  (right - left) / 2;
            if(target == nums[mid]){
                return mid;
            }
            else if(nums[mid] < target){
                   left =  mid+1;
            }else {
                right = mid-1;
            }
        }
        return -1;
    }

    public static int firstOccurancesInBinarySearch(int[] nums,int target){
        int left =0, right = nums.length - 1, result = -1;
        // 1, 3, 5, 7, 7, 9, 11, 13, 15, 16
        while(left<= right){
            int mid = left + (right - left) / 2;
            if(nums[mid] == target){
                result = mid;
                right = mid - 1;
            }else if( nums[mid] < target){
                left = mid + 1;
            }else {
                right = mid - 1;
            }
        }
        return result;
    }

    public static int lastOccurancesInBinarySearch(int[] nums,int target){
        int left =0, right = nums.length - 1, result = -1;
        // 1, 3, 5, 7, 7, 9, 11, 13, 15, 16
        while(left<= right){
            int mid = left + (right - left) / 2;
            if(nums[mid] == target){
                result = mid;
                left = mid + 1;
            }else if( nums[mid] < target){
                left = mid + 1;
            }else {
                right = mid - 1;
            }
        }
        return result;
    }
}