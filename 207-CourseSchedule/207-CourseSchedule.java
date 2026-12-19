// Last updated: 19/12/2026, 21:42:54
class Solution {
    public boolean canFinish(int V, int[][] edges) {
         ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        int[] indeg = new int[V];
        for(int i=0;i<V;i++){
            adj.add(new ArrayList<>());
        }
        for(int i=0;i<edges.length;i++){
            indeg[edges[i][1]]++;
            adj.get(edges[i][0]).add(edges[i][1]);
            
        }
        Queue<Integer> q = new LinkedList<>();
        for(int i=0;i<V;i++){
            if(indeg[i] == 0){
                q.add(i);
            }
        }
        int count = 0;
        while(!q.isEmpty()){
            int temp = q.poll();
            count++;
            for(int i=0;i<adj.get(temp).size();i++){
                int child = adj.get(temp).get(i);
                indeg[child]--;
                if(indeg[child] == 0){
                    q.add(child);
                }
            }
        }
        if(count == V){
           return true;
        }else{
            return false;
        }
    }
        
    
}

