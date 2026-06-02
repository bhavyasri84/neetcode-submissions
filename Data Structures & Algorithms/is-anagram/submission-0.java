class Solution {
    public boolean isAnagram(String s, String t) {


        int[] freq = new int[26];
      
        if(s.length() != t.length()) return false;
        int sc;
        int tc;
        //System.out.println((int)'a');

        for(int i = 0;i< s.length() ; i++){
            
            sc = (int)s.charAt(i)-97 ;
            tc = (int)t.charAt(i) -97;
            
            freq[sc]++;
            freq[tc]--;
        }

        for(int i=0;i<freq.length;i++){
           if(freq[i] != 0) return false;
        }
        return true;
    }
}
