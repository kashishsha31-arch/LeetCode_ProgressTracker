class Solution {
    public int firstMatchingIndex(String s) {
      
        int min=Integer.MAX_VALUE;
       char[] arr= s.toCharArray();
       int  n=arr.length;
        for(int i=0;i<n;i++)
        {
           if(arr[i]==arr[n-i-1])
            {
            min=Math.min(min,i);
            
            return min;
            }
        }
        return -1;
//return min == Integer.MAX_VALUE ? -1:min;        
    }
   
}