class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length()!=t.length()){
            return false;
        }

        int n=s.length();
        int freq[]= new int[26];

        for(int i=0;i<n;i++){
            char ch=s.charAt(i);
            char cm=t.charAt(i);

            freq[ch-'a']++;
            freq[cm-'a']--;
            
        }
        for(int x:freq){
            if(x!=0){
                return false;
            }
        }
        return true;
    }
}