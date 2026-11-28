class Solution {
    public boolean wordPattern(String pattern, String s) {
         HashMap<Character, String> mapCS = new HashMap<Character, String>();
        HashMap<String, Character> mapSC = new HashMap<String, Character>();
        String[] word = s.split(" ");

        if(pattern.length() != word.length){
            return false;
        }

        for(int i = 0; i < pattern.length() ; i++){

            char c = pattern.charAt(i);
            String w = word[i];

            if (mapCS.containsKey(c)){
                if(!mapCS.get(c).equals(w)){
                    return false;
                }
            }else {
                mapCS.put(c, w);
            }

            if(mapSC.containsKey(w)){
                if(!mapSC.get(w).equals(c)){
                    return false;
                }
            }else {
                mapSC.put(w, c);
            }
        }

        return true;
    }
}