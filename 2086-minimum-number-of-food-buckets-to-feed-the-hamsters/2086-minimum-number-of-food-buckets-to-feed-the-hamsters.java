class Solution {
    public int minimumBuckets(String hamsters) {
        char[] arr=hamsters.toCharArray();
        int buckets=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]!='H')
            continue;
            if(i > 0 && arr[i - 1] == 'B')
            continue;
            if(i+1<arr.length && arr[i+1]=='.'){
                buckets++;
                arr[i+1]='B';
            }else if(i>0 && arr[i-1]=='.'){
                arr[i-1]='B';
                buckets++;
            }else{
                return -1;
            }
        }
        return buckets;
    }
}