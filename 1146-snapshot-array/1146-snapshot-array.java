class SnapshotArray {
    List<int[]> arr[] ;
    int snapCounter;
    public SnapshotArray(int length) {
        arr = new ArrayList[length];
        for(int i=0;i<length;i++){
            arr[i] = new ArrayList<>();
            arr[i].add(new int[]{0,-1});
        }
        snapCounter = 0;
        
    }
    
    public void set(int index, int val) {
      arr[index].add(new int[]{val,snapCounter});
        
    }
    
    public int snap() {
       return snapCounter++;
        
    }
    
    public int get(int index, int snap_id) {
        List<int[]> list = arr[index];
        return binarySearch(list,snap_id);

        
    }

    private int binarySearch(List<int[]> list, int target){
        int l =0;
        int r = list.size()-1;
        int ans =0;
        while(l<=r){
            int mid = l+(r-l)/2;
            if(list.get(mid)[1]<=target){
               ans = list.get(mid)[0];
                l=mid+1;
            }else{
                r=mid-1;
                
            }
        }
        return ans;

    }
}

/**
 * Your SnapshotArray object will be instantiated and called as such:
 * SnapshotArray obj = new SnapshotArray(length);
 * obj.set(index,val);
 * int param_2 = obj.snap();
 * int param_3 = obj.get(index,snap_id);
 */