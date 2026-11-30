package com.Arrays;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;

import org.junit.Test;

public class TwoSumTest {
    @Test
    public void testTwoSum_ObjectCreation_pass() {
        TwoSum twoSum = new TwoSum();
        assertNotNull(twoSum);
    }

    @Test
    /*nums = [2,5,4,11,15]
    target = 9
    */
    public void testTwoSum_TargetAvailable_pass() {
        TwoSum twoSum = new TwoSum();
        int[] nums = {2,5,4,11,15};
        int target = 9;
        int[] result = twoSum.twoSum(nums, target);
        assertNotNull(result);
        assertEquals(1, result[0]);
        assertEquals(2, result[1]);
    }

     @Test
    /*nums = [2,5,11,4,15]
    target = 9
    */
    public void testTwoSum_TargetAvailable2_pass() {
        TwoSum twoSum = new TwoSum();
        int[] nums = {2,5,11,4,15};
        int target = 9;
        int[] result = twoSum.twoSum(nums, target);
        assertNotNull(result);
        assertEquals(1, result[0]);
        assertEquals(3, result[1]);
    }

    @Test
    /*nums = [2,5,11,4,15]
    target = 9
    */
    public void testTwoSum_TargetNotAvailable_pass() {
        TwoSum twoSum = new TwoSum();
        int[] nums = {2,5,11,4,15};
        int target = 10;
        int[] result = twoSum.twoSum(nums, target);
        assertNull(result);
    }

    @Test
    /*nums = [2,5,11,4,15]
    target = 9
    */
    public void testTwoSumWhileLoop_TargetAvailable_pass() {
        TwoSum twoSum = new TwoSum();
        int[] nums = {2,5,11,4,15};
        int target = 9;
        int[] result = twoSum.twoSumUsingWhileLoop(nums, target);
        assertNotNull(result);
        assertEquals(1, result[0]);
        assertEquals(3, result[1]);
    }
    @Test
    /*nums = [2,5,11,4,15]
    target = 9
    */
    public void testTwoSumWhileLoop_TargetNotAvailable_pass() {
        TwoSum twoSum = new TwoSum();
        int[] nums = {2,5,11,4,15};
        int target = 10;
        int[] result = twoSum.twoSumUsingWhileLoop(nums, target);
        assertNull(result);
    }
}
