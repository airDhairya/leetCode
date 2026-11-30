package com.Arrays;

/*
    You are given an array of integers nums and an integer target, return indices of the two numbers such that they add up to target.

You may assume that each input would have exactly one solution, and you may not use the same element twice.

You can return the answer in any order.

 

Example 1:

Input: nums = [2,7,11,15], target = 9

Output: [0,1]

Explanation:

The sum of nums[0] and nums[1] is 2 + 7 = 9, which equals the target. Therefore, the indices [0, 1] are returned.

Example 2:

Input: nums = [3,2,4], target = 6

Output: [1,2]

Explanation:

The sum of nums[1] and nums[2] is 2 + 4 = 6, which equals the target. Therefore, the indices [1, 2] are returned.

Example 3:

Input: nums = [3,3], target = 6

Output: [0,1]

Explanation:

The sum of nums[0] and nums[1] is 3 + 3 = 6, which equals the target. Therefore, the indices [0, 1] are returned.

 

Constraints:

2 <= nums.length <= 104
-109 <= nums[i] <= 109
-109 <= target <= 109
Only one valid answer exists.
 
*/
public class TwoSum {
   public int[] twoSum(int[] nums, int target) {
        for(int firstPointer = 0; firstPointer < nums.length - 1; firstPointer++){
			for(int secondPointer = firstPointer + 1; secondPointer < nums.length; secondPointer++){
				if(nums[firstPointer] + nums[secondPointer] == target){
                    int[] resultArray = new int[2];
					resultArray[0] = firstPointer;
					resultArray[1] = secondPointer;
					return resultArray;
				}
			}
		}
        return null;
    }
    public int[] twoSumUsingWhileLoop(int[] nums, int target){
        int firstPointer = 0;
        while(firstPointer < nums.length - 1){
            int secondPointer = firstPointer + 1;
            while(secondPointer < nums.length){
                if(nums[firstPointer] + nums[secondPointer] == target){
                    int[] result = new int[2];
                    result[0] = firstPointer;
                    result[1] = secondPointer;
                    return result;
                }
                secondPointer++;
            }
            firstPointer++;
        }
        return null;
    }

    public class ThreeSum {
    public int[] threeSum(int[] nums, int target) {
        for(int firstPointer = 0; firstPointer < nums.length - 2; firstPointer++){
            for(int secondPointer = firstPointer + 1; secondPointer < nums.length - 1; secondPointer++){
                for(int thirdPointer = secondPointer + 1; thirdPointer < nums.length; thirdPointer++){
                    if(nums[firstPointer] + nums[secondPointer] + nums[thirdPointer] == target){
                        int[] resultArray = new int[3];
                        resultArray[0] = firstPointer;
                        resultArray[1] = secondPointer;
                        resultArray[2] = thirdPointer;
                        return resultArray;
                    }
                }
            }
        }
        return null;
    }
    
}
}
