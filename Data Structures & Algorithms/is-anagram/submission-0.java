class Solution {
    public boolean isAnagram(String s, String t) {

        if(s.length() != t.length()){
            return false;
        }

        Map<Character, Integer> sCharOccurence = new HashMap<Character, Integer>();
        Map<Character, Integer> tCharOccurence = new HashMap<Character, Integer>();

        char[] sCharArray = new char[s.length()];
        char[] tCharArray = new char[t.length()];

        sCharArray = s.toCharArray();
        tCharArray = t.toCharArray();

        for(int i = 0; i < s.length(); i++){
            sCharOccurence.put(sCharArray[i], sCharOccurence.getOrDefault(sCharArray[i],0)+1);
            tCharOccurence.put(tCharArray[i], tCharOccurence.getOrDefault(tCharArray[i],0)+1);
        }

        for(Map.Entry<Character, Integer> entry: sCharOccurence.entrySet()){
            char cKey = entry.getKey();
            int count = entry.getValue();

            if(!tCharOccurence.containsKey(cKey)){
                return false;
            }
            if(tCharOccurence.get(cKey) != count){
                return false;
            }
        }
        return true;


    }
}
