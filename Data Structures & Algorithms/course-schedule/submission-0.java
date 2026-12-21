class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {        

        // Convert endge list into adjacentList    
        List<List<Integer>> adjacentList = new ArrayList<>();
        for(int i = 0 ; i < numCourses; i++){
            adjacentList.add(new ArrayList<>());
        }
        for(int[] edge : prerequisites){
            adjacentList.get(edge[1]).add(edge[0]);
        }

        boolean[] visited = new boolean[numCourses];
        boolean[] inPath = new boolean[numCourses];

        for(int i = 0 ; i < numCourses; i++){
            if(!visited[i]){
                if(!dfs(adjacentList, visited, inPath, i)){
                    return false;
                }
            }            
        }
        return true;        
    }

    public boolean dfs(List<List<Integer>> adjacentList, boolean[] visited, boolean[] inPath, int vertex){
        if(inPath[vertex]){
            return false;
        }
        if(visited[vertex]){
            return true;
        }        
        visited[vertex] = true; 
        inPath[vertex] = true;     
        
        for(Integer node : adjacentList.get(vertex)){            
            if(!dfs(adjacentList, visited, inPath, node)){
                return false;
            }
        }   
        inPath[vertex] = false;          
        return true;
    }
}