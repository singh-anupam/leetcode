class StockPrice {

    Map<Integer,Integer> map;
    PriorityQueue<int[]> min;
    PriorityQueue<int[]> max;
    int curr;


    public StockPrice() {
        map = new HashMap<>();
        min = new PriorityQueue<>((a,b)->a[1]-b[1]);
        max = new PriorityQueue<>((a,b)->b[1]-a[1]);
        curr =0;
        
    }
    
    public void update(int timestamp, int price) {
        curr = Math.max(timestamp,curr);
        //   if(!map.containsKey(timestamp)){
            max.offer(new int[]{timestamp,price});
            min.offer(new int[]{timestamp,price});
        //   }
            map.put(timestamp,price);
          
        
    }
    
    public int current() {
        return map.get(curr);
        
    }
    
    public int maximum() {
        int peek[] = max.peek();
        while(peek[1]!=map.get(peek[0])){
            max.poll();
            max.offer(new int[]{peek[0],map.get(peek[0])});
            peek = max.peek();
        }
        
        return max.peek()[1];
        
    }
  
    
    public int minimum() {
        int peek[] = min.peek();
        while(peek[1]!=map.get(peek[0])){
            min.poll();
            min.offer(new int[]{peek[0],map.get(peek[0])});
            peek = min.peek();
        }
        
        return min.peek()[1];
        
    }
}

/**
 * Your StockPrice object will be instantiated and called as such:
 * StockPrice obj = new StockPrice();
 * obj.update(timestamp,price);
 * int param_2 = obj.current();
 * int param_3 = obj.maximum();
 * int param_4 = obj.minimum();
 */