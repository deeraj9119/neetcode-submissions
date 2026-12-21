class Solution {
    public boolean isAnagram(String s, String t) {

        if(s.length() != t.length()){
            return false;
        }

        Map<Character, Integer> sCharOccurence = new HashMap<Character, Integer>();
        Map<Character, Integer> tCharOccurence = new HashMap<Character, Integer>();

        for(int i = 0; i < s.length(); i++){
            sCharOccurence.put(s.charAt(i), sCharOccurence.getOrDefault(s.charAt(i),0)+1);
            tCharOccurence.put(t.charAt(i), tCharOccurence.getOrDefault(t.charAt(i),0)+1);
        }

        /*for(Map.Entry<Character, Integer> entry: sCharOccurence.entrySet()){
            char cKey = entry.getKey();
            int count = entry.getValue();
            
            if(!tCharOccurence.containsKey(cKey)){
                return false;
            }
            if(tCharOccurence.get(cKey) != count){
                return false;
            }
        }
        return true;*/

        return sCharOccurence.equals(tCharOccurence);
    }
}
