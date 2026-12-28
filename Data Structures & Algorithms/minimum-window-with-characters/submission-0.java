class Solution {
    public String minWindow(String s, String t) {

        int minLength=Integer.MAX_VALUE;
        int sIndex=-1;
        int l=0, r=0;
        int count=0;
        Map<Character, Integer> map= new HashMap();

        for(int i=0; i<t.length(); i++){
            map.put(t.charAt(i), map.getOrDefault(t.charAt(i), 0)+1);
        }

        while(r<s.length()){
            char ch=s.charAt(r);
          if(map.containsKey(ch) && map.get(ch)>0){
            count++;
          }

          map.put(ch, map.getOrDefault(ch, 0)-1);

          while(count==t.length()){
            if(r-l+1<minLength){
                minLength=r-l+1;
                sIndex=l;
            }

            map.put(s.charAt(l), map.getOrDefault(s.charAt(l), 0)+1);
            if(map.get(s.charAt(l))>0){
                count--;
            }

            l++;
          }

          r++;
        }

        return sIndex == -1 ? "" : s.substring(sIndex, sIndex+minLength);
        
    }
}
