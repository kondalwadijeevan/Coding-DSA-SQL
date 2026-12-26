class Solution {
    public List<String> summaryRanges(int[] nums) {
        List<String>res=new ArrayList<>();
        int i=0;
        while(i<nums.length){
            int st=nums[i];
            while(i+1<nums.length && nums[i+1]==nums[i]+1){
                i++;
            }
            int end=nums[i];
            if(st==end){
                res.add(String.valueOf(st));
            }else{
                res.add(st+"->"+end);
            }i++;
        }return res;
    }
}