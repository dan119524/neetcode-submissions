class Solution {
   public String minWindow(String s, String t){
    if(t.isEmpty()) return "";

    Map<Character,Integer>need = new HashMap<>();
    for(char c:t.toCharArray())
    need.put(c,need.getOrDefault(c,0)+1);

    Map<Character,Integer>window = new HashMap<>();
    int have =0 ,required = need.size();

    int bestLen = Integer.MAX_VALUE, bestStart = 0;
    int l=0;

    for(int r = 0; r < s.length(); r++){
        char c = s.charAt(r);
        window.put(c,window.getOrDefault(c,0)+1);

        if(need.containsKey(c) && window.get(c).equals(need.get(c)))
        have++;

        while(have == required){
            if(r - l + 1 < bestLen){
                bestLen = r - l + 1;
                bestStart = l;
            }
            char left = s.charAt(l);
            window.put(left, window.get(left) - 1);

            if(need.containsKey(left) && window.get(left) < need.get(left)) have--;
            l++;
        }
    }
    return bestLen == Integer.MAX_VALUE? "": s.substring(bestStart, bestStart + bestLen);

   }
}
