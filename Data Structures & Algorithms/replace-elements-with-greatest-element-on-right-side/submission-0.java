class Solution {
    public int[] replaceElements(int[] arr) {

    // int n= arr.length;
    // int[] res= new int[n];
    // for(int i=0; i<n-1; i++){
    //     int maxRight=arr[i+1];
    //     for(int j=i+2; j<n;j++){
    //         maxRight=Math.max(maxRight, arr[j]);
    //     }
    //     res[i]=maxRight;
    // }

    //    res[n-1]=-1;  
    //    return res;

    int n=arr.length;
    int maxRight=-1;

    for(int i=n-1; i>=0; i--){
    int current= arr[i];
    arr[i]=maxRight;
     maxRight= Math.max(maxRight, current);
    }
    return arr;
    }
}