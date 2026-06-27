class Solution {
    public int lengthOfLongestSubstring(String s) {
        ArrayList<String> set = new ArrayList<>();
        String contiguos = "";

        for(int i=0 ; i < s.length() ; i++){
            if (contiguos.indexOf(s.charAt(i)) == -1){
                contiguos = contiguos + s.charAt(i);
            }
            else{
                set.add(contiguos);
                int index = contiguos.lastIndexOf(s.charAt(i));
                contiguos = contiguos.substring(index+1)+s.charAt(i);
                
            }
        }
       int result = 0;
        set.add(contiguos);

        for(int i=0 ; i < set.size();i++){
            if(set.get(i).length() > result){
                result = set.get(i).length();
            }
        }
        // return contiguos.length();
        return result;
    }
}
