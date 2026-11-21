public class RemoveDuplicates {

    public static void main(String[] args) {
        int nums[] ={0, 0, 1, 1, 1, 2, 2, 3, 3, 4};

        int slow=0;
        for(int fast=1; fast< nums.length; fast++){

            if(nums[fast]!= nums[slow]){
                slow++;
                nums[slow] = nums[fast];
            }

        }

        for(int i=0; i< slow+1; i++){
            System.out.println(nums[i]);
        }
    }
}
