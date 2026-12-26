class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
      boolean[] arr=new boolean[101];
       //toggle each bulb
       for(int bulb:bulbs){
        arr[bulb]=!arr[bulb];
       } 
       List<Integer> res=new ArrayList<>();
       //collect bulb that are on
       for(int i=1;i<=100;i++){
        if (arr[i]){
            res.add(i);
        }
       }
       return res;
    }
}