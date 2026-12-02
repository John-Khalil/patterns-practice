import java.util.Arrays;
import java.util.HashMap;

public class TwoSum {

  public static int[] _twoSum(int[] nums, int target) {

    HashMap<Integer,Integer> numbersHashMap=new HashMap<>();
    for(int i=0;i<nums.length;i++){
      numbersHashMap.put(nums[i],i);
    }

    for(int i=0;i<nums.length;i++){
      if(numbersHashMap.containsKey((target-nums[i]))){
        return new int[]{i,numbersHashMap.get((target-nums[i]))};
      }
    }
    return new int[]{};



  }

  public static int[] twoSum(int[] nums, int target) {

        HashMap<Integer, Integer> numbersHashMap = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {

            int complement = target - nums[i];

            if (numbersHashMap.containsKey(complement)) {
                return new int[]{
                    numbersHashMap.get(complement),
                    i
                };
            }

            numbersHashMap.put(nums[i], i);
        }

        return new int[]{};
    }

  public static void main(String[] args) {

    int[] nums={2, 7, 11, 15};
    System.out.println(Arrays.toString(twoSum(nums, 9)));

  }
}
