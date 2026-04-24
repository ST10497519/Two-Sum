package za.co.myemeris.st10497519.twosum;


public class TwoSum {

 
    public static void main(String[] args) {
        int[] Test1 = {2, 7, 11, 15};
        int target1 = 9;
        System.out.println("Test Case 1: " + java.util.Arrays.toString(twoSum(Test1, target1)));
    }
    
        public static int[] twoSum(int[] nums, int target) {
            //Outer loop - pick first number
            for (int i = 0; i < nums.length - 1 ; i++) {
                // Inner loop - pick second number
                for (int j = i +1 ; j <nums.length; j++) {
                    // Check if the pair sums to target
                    if (nums[i] + nums[j] == target ) {
                        return new int[]{ i, j};
                    }
                }
            }
            return null; //guaranteed not reached
        }
    }

