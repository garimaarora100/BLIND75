import java.util.HashMap;
import java.util.Map;
public class tosum{
    public int[] twosum(int nums[], int target){
        Map<Integer, Integer> map = new HashMap<>();
        for(int i=0;i<nums.length;i++){
            map.put(nums[i], i);
        }
        for(int i=0;i<nums.length;i++){
            int need = target-nums[i];
            if(map.containsKey(need) && map.get(need) !=i){
                return new int[]{ i, map.get(need)};
            }
        }
        return new int[]{};
    }
    public static void main(String[] args) {
        int nums[] = {2,7,11,15};
        int target = 13;
        tosum solution = new tosum();
        int result[] = solution.twosum(nums, target);
        System.out.println("Indices: " + result[0] + ", " + result[1]);
    }
}