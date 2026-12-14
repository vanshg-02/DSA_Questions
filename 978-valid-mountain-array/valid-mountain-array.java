class Solution {
    public boolean validMountainArray(int[] arr) {
        int max=0;
        int index=0;
        if(arr.length<3){
            return false;
        }
        for(int i=0;i<arr.length-1;i++){
            if(arr[i+1]>arr[i]){
                max=Math.max(max,arr[i+1]);
                index=i+1;
            }
            else{
                break;
            }
        }
        if(index==arr.length-1 || index==0){
            return false;
        }
        for(int i=index;i>0;i--){
            if(arr[i-1]>arr[i]){
                return false;
            }
        }
        for(int i=index;i<arr.length-1;i++){
            if(arr[i+1]>=arr[i]){
                return false;
            }
        }
        return true;
    }
}