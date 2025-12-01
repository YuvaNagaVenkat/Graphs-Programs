import java.util.*;
public class DFS {
  Map<Integer,List<Integer>> adjList=new HashMap<>();
  public void addEdge(int vertex1,int vertex2){
    adjList.putIfAbsent(vertex1,new ArrayList<>());
    adjList.putIfAbsent(vertex2,new ArrayList<>());
    adjList.get(vertex1).add(vertex2);
    adjList.get(vertex2).add(vertex1);
  }
  public void PrintGraph(){
    for(var e:adjList.entrySet()){
      System.out.println(e.getKey()+":"+e.getValue());
    }
  }
  public ArrayList<Integer> dfs(){
    ArrayList<Integer> res=new ArrayList<>();
    int[] visited=new int[adjList.size()+1];
    helper(res,visited,1);
    return res;
  }
  public void helper(ArrayList<Integer> res,int[] visited,int val){
    res.add(val);
    visited[val]=1;
    for(int i=0;i<adjList.get(val).size();i++){
      int v=adjList.get(val).get(i);
      if(visited[v]!=1){
        helper(res, visited,v);
      }
    }
  }
  public static void main(String[] args) {
    DFS g=new DFS();
    g.addEdge(1, 2);
    g.addEdge(1,3);
    g.addEdge(2,5);
    g.addEdge(2,6);
    g.addEdge(3,4);
    g.addEdge(3,7);
    g.addEdge(4,8);
    g.addEdge(7,8);
    g.PrintGraph();
    System.out.println(g.dfs());
  }
}
