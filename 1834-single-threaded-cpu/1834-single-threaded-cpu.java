class Solution {
    public int[] getOrder(int[][] tasks) {
        
     
        int arr[][] = new int[tasks.length][3];
        for(int i=0;i<tasks.length;i++)
        {
            arr[i][0]=tasks[i][0];
            arr[i][1]=tasks[i][1];
            arr[i][2] = i;
        }
        
        Arrays.sort(arr,(a,b)->a[0]-b[0]);
        int ans[] = new int[tasks.length];
        Queue<int[]> q = new PriorityQueue<>((a,b)->a[1]-b[1]==0?a[2]-b[2]:a[1]-b[1]);
    
        // for(int i=0;i<arr.length;i++)
        //     System.out.println(arr[i][0]+" "+arr[i][1]+" "+arr[i][2]+" ");
            
  
        
        int idx=0;
        long prev=0;
    
        int x=0;
        while(idx<tasks.length || q.size()>0)
        {
            if(q.isEmpty() && prev<=arr[idx][0])
                prev= arr[idx][0];
            

            while(idx<tasks.length && arr[idx][0]<=prev)
                q.offer(arr[idx++]);
            int rm[] = q.poll();
            prev+=rm[1];
         
            ans[x++]=rm[2];
        
        }
        return ans;
        
    }
}