package logic.arrays;

public class ArrayExceptSelf {

    public static void main(String[] args){
        int[] nums = {1,2,3,4};
        System.out.println(productExcpectSelft(nums).toString());
    }

    public static int[] productExcpectSelft(int[] nums){
        int[] resultArr = new int[nums.length];
        int currentPosition = 0;
        while(currentPosition < nums.length){
            int currentValue = 0;
            for(int i=0; i<nums.length; i++){
                if(i == currentPosition){
                    continue;
                }

                if(currentValue == 0){
                    currentValue = nums[i];
                    continue;
                }

                currentValue *= nums[i];

            }
            resultArr[currentPosition] = currentValue;
            currentPosition++;
        }

        return resultArr;
    }
}

/*
Problem:
    Given an array nums of n integers where n > 1, return an array output such that output[i] is equal to the product of all the elements of nums except nums[i].
    Input: nums = [1, 2, 3, 4]
    Output: [24, 12, 8, 6]
    Explanation: For the given array, the product of all elements except nums[0] is 2*3*4=24, for nums[1] is 1*3*4=12, and so on.

Constraints:
    You cannot use division.
    Solve it with O(n) time complexity and without using extra space (output array doesn't count as extra space).
Notes:
    The output array output does not count as extra space, and you are allowed to modify the input array nums.
    It's guaranteed that the product of the array elements is within the integer range.
Hint:
    Think about calculating the product of all elements to the left of each element and the product of all elements to the right of each element.
    Challenge Extension:
    Solve the problem with O(1) space complexity.

    public static int[] productExceptSelf(int[] nums) {
        // Your code here
    }
*/
