class Solution {
    public int minimumEffortPath(int[][] heights) {
        int dirs[][] = new int[][]{{-1,0},{1,0},{0,-1},{0,1}};
        int cost[][] = new int[heights.length][heights[0].length];
        for(int a[] : cost){
            Arrays.fill(a,Integer.MAX_VALUE);
        }
        PriorityQueue<int[]> pq = new PriorityQueue<>((a,b)->a[2]-b[2]);
        pq.offer(new int[]{0,0,0});
        cost[0][0]=0;
        while(pq.size()>0){
            int rm[] = pq.poll();
            int x = rm[0];
            int y = rm[1];
            if(x==heights.length-1 && y==heights[0].length-1){
                return cost[x][y];
            }
            int c = rm[2];
            for(int dir[] : dirs){
                int nx = rm[0]+dir[0];
                int ny = rm[1]+dir[1];
                if(isValid(nx,ny,heights.length,heights[0].length)){
                int nc = Math.max(Math.abs(heights[x][y]-heights[nx][ny]),c);
                if(cost[nx][ny]>nc){
                    cost[nx][ny]=nc;
                    pq.offer(new int[]{nx,ny,nc});
                }
                }

            }
        }

        return -1;
        
    }

    private boolean isValid(int i, int j, int x, int y){
        if(i<0 || j<0 || i>=x || j>=y)
        return false;
        return true;
    }
}