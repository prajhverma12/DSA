import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;

public class TwoSum {
    public int[] twoSum() {
        int[] nums = {2,7,11,15};
        int target = 9;
        int len = nums.length;
        List<Map.Entry<Integer, Integer>> inums = new ArrayList<>();
        for(int i = 0; i < len; i++) {
            inums.add(new AbstractMap.SimpleEntry<>(nums[i], i));
        }
        inums.sort(Comparator.comparingInt(Map.Entry::getKey));

        // for(Map.Entry<Integer, Integer> entry : inums){
        //     System.out.println("Value: " + entry.getKey() + ", Original Key: "+ entry.getValue());
        // }

        int start = 0;
        int end = len - 1;
        int sum = 0;
        while(start < end) {
            sum = inums.get(start).getKey() + inums.get(end).getKey();
            if(sum == target){
                return new int[]{inums.get(start).getValue(), inums.get(end).getValue()};
            }
            else if (sum < target){
                start++;
            }
            else{
                end--;
            }
        }
        
        return null;
    }

    public static void main(String[] args) {
        Demo demo = new Demo();
        int[] result = demo.twoSum();
        if(result != null) {
            System.out.println("Indices: " + result[0] + ", " + result[1]);
        } else {
            System.out.println("No two sum solution found.");
        }
    }
}
