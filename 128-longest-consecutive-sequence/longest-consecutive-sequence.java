class Solution {
     public int longestConsecutive(int[] nums) {
        int longest = 0;
        HashSet<Integer> set = new HashSet<>();

        for(int n : nums){
            set.add(n);
        }

        for(int n: set){
            int lenght = 1;
            if(!set.contains(n - 1)){
                while (set.contains(n + lenght)){
                    lenght++;
                }
                 longest = Math.max(longest, lenght);
            }
            
        }

        return longest;
    }
}