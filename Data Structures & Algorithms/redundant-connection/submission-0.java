class Solution {
    public int[] findRedundantConnection(int[][] edges) {

        List<List<Integer>> adjacencyList = new ArrayList<>();
        for(int i = 0; i <= edges.length; i++){
            adjacencyList.add(new ArrayList<>());      
        }

        for(int[] edge: edges){
            adjacencyList.get(edge[0]).add(edge[1]);
            adjacencyList.get(edge[1]).add(edge[0]);
        }

        for(int i = edges.length-1; i >= 0; i--){
            if(bfs(adjacencyList, edges[i][0], edges[i][1])){
                return edges[i];
            }
        }
        return new int[]{};        
    }

    private boolean bfs(List<List<Integer>> adjacencyList, int source, int target){      
        boolean visited[] = new boolean[adjacencyList.size()];
        Deque<Integer> queue = new ArrayDeque<>();        
        visited[source] = true;        
        queue.offer(source);        
        
        // remove the edge from adjacentlist        
        adjacencyList.get(source).remove(Integer.valueOf(target));
        adjacencyList.get(target).remove(Integer.valueOf(source));        

        while(!queue.isEmpty()){
            Integer node = queue.poll();            
            if(node == target){
                return true;
            }
            for(int neighbour  : adjacencyList.get(node)){                
                if(!visited[neighbour]){                    
                    visited[neighbour] = true;
                    queue.offer(neighbour);
                }
            }
        }
        
        // Add the edge back
        adjacencyList.get(source).add(Integer.valueOf(target));
        adjacencyList.get(target).add(Integer.valueOf(source));

        return false;
    }
}