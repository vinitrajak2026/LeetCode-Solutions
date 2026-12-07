class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
      HashMap<Integer,Integer> m=new HashMap<>();
      Stack<Integer> s=new Stack<>();
      for(int num:nums2){
        while(!s.isEmpty() && num>s.peek()){
            int smaller=s.pop();
            m.put(smaller,num);
        }
        s.push(num);
      } 
      int[] ans=new int[nums1.length];
      for(int i=0;i<nums1.length;i++){
        ans[i]=m.getOrDefault(nums1[i],-1);
      }
      return ans;
    }
}