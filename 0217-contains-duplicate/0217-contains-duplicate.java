class Solution {
    public boolean containsDuplicate(int[] nums) {
        HashSet <Integer> val=new HashSet<>();
        for(int n:nums){
          if(val.contains(n)){
            return true;
          } 
          val.add(n);          
        }
    return false;
    }
}