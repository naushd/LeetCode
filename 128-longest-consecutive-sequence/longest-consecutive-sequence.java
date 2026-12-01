class Solution {
     public int longestConsecutive(int[] nums) {
        int longest = 0;
        HashSet<Integer> set = new HashSet<>();

        for(int n : nums){
            set.add(n);
        }

        for(int n: set){
            int lenght = 1;
            boolean flag = false;
            if(!set.contains(n - 1)){
                while (set.contains(n + lenght)){
                    lenght++;
                    flag = true;
                }
                 longest = Math.max(longest, lenght);
            }
            
        }

        return longest;
    }
}