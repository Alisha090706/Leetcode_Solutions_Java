class Solution {
    public int[][] validArrangement(int[][] pairs) {
        HashMap<Integer,ArrayList<Integer>> adj=new HashMap<>();
        HashMap<Integer,Integer> indegree=new HashMap<>();
        HashMap<Integer,Integer> outdegree=new HashMap<>();
        for(int[] pair:pairs){
            adj.putIfAbsent(pair[0],new ArrayList<>());
            adj.get(pair[0]).add(pair[1]);
            indegree.put(pair[1],indegree.getOrDefault(pair[1],0)+1);
            outdegree.put(pair[0],outdegree.getOrDefault(pair[0],0)+1);
        }
        int startNode=pairs[0][0];
        for(int i:adj.keySet()){
            int out = outdegree.getOrDefault(i, 0);
            int inDeg = indegree.getOrDefault(i, 0);
            if (out > inDeg) {
                startNode = i;
                break;
            }
        }
        ArrayList<Integer> path=new ArrayList<>();
        Stack<Integer> st=new Stack<>();
        st.push(startNode);
        while(!st.isEmpty()){
            int node=st.peek();
            ArrayList<Integer> neighbours = adj.get(node);
            if(neighbours!=null && !neighbours.isEmpty()){
                int nextNode= neighbours.remove(neighbours.size()-1); // remove the last neighbor
                st.push(nextNode);
            }
            else{
                path.add(st.pop());
            }
        }
        Collections.reverse(path);
        int[][] result = new int[pairs.length][2];
        for (int i = 0; i < path.size() - 1; i++) {
            result[i][0] = path.get(i);
            result[i][1] = path.get(i + 1);
        }
        return result;
    }
}