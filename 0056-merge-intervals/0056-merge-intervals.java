class Solution {
    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals,
        (a,b) -> a[0]==b[0] ? a[1]-b[1] : a[0]-b[0]);
        Stack<int[]> list = new Stack<>();
        int n = intervals.length;
        for(int i=0;i<n;i++){
            if(i>0){
                if(intervals[i][0]<=list.peek()[1]){
                    int[] prev = list.pop();
                    list.push(new int[]{prev[0],Math.max(prev[1],intervals[i][1])});
                }
                else{
                    list.push(new int[]{intervals[i][0],intervals[i][1]});
                }
            }
            else{
                list.push(new int[]{intervals[i][0],intervals[i][1]});
            }
        }
        int m = list.size();
        int[][] res = new int[m][2];
        for(int i=m-1;i>=0;i--){
            int[] curr = list.pop();
            res[i] = new int[]{curr[0],curr[1]};
        }
        return res;
    }
}