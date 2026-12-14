class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        Stack<Integer> stack  = new Stack<>();
        int ans[] = new int[temperatures.length];
        for(int i=temperatures.length-1;i>=0;i--){
            int curr = temperatures[i];
            while(stack.size()>0 && temperatures[stack.peek()]<=curr){
                stack.pop();
            }
            ans[i]=stack.size()==0?0:stack.peek()-i;
            stack.push(i);

        }
        return ans;
        
    }
}