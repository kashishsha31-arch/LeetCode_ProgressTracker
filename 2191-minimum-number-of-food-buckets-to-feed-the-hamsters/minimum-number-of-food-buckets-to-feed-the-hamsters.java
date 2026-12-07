class Solution {
    public int minimumBuckets(String hamsters) {
        // first mwe need to feed all the hamsters 
        // left or right min atleast 1 bucket should be there for each hamster , then he can be fed 
        // to return min buckets required to feed all hamsters 
        //H -> hamster . -> empty 
        //suppose given str-> H..H.H.. 3 will be min here max 5 
        // HHH... -> -1  OR H.H ->-1 

        // 2 hamsters can eat from same bucket -> allowe d as per quesn
      

      char[] arr=hamsters.toCharArray();
      int count=0;
      int i=0;
      int n=arr.length;
      while(i<n)
      {
        if(arr[i]=='H' )
        { 
           if(((i+1)<n && arr[i+1]=='.' ))
           {
               count++;
               i+=3;
           }      
           else if(  ((i-1)>=0) && arr[i-1]=='.' )
           {
            count++;
            i++; //take care of next hamster also 
           }
           else
           {
            return -1;
           }
}//if
else
{
    i++;
}
}
        return count;



    }
}