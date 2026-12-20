class Solution {
    public boolean containsDuplicate(int[] nums) {
       //hashset to store only unique elem
       HashSet<Integer> s=new HashSet<>();

for(int num :nums)//"nums" arr mein se ek-ek kr var "num" mein dalna
       {
//add(num) returns:true  -> if num is not already present else false
 if(!s.add(num)){
    //number already present so dublicate found "!false=true"
    return true;
 }
       } 
       return false;
    }
}

// //brute force
// class Solution {
//     public boolean containsDuplicate(int[] nums) {

//         int n = nums.length;

//         // Compare every element with the remaining elements
//         for (int i = 0; i < n; i++) {

//             for (int j = i + 1; j < n; j++) {

//                 // Check whether two elements are equal
//                 if (nums[i] == nums[j]) {
//                     return true;
//                 }
//             }
//         }

//         // No duplicate found
//         return false;
//     }
// }