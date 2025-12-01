import java.util.*;
public class BFS {
  Map<Integer,List<Integer>> adjList=new HashMap<>();
  public void addEdge(int vertex1,int vertex2){
    adjList.putIfAbsent(vertex1,new ArrayList<>());
    adjList.putIfAbsent(vertex2,new ArrayList<>());
    adjList.get(vertex1).add(vertex2);
    adjList.get(vertex2).add(vertex1);
  }
  public void printGraph(){
    for(var v:adjList.entrySet()){
      System.out.println(v.getKey()+":"+v.getValue());
    }
  }
  public ArrayList<Integer> bfs(){
    ArrayList<Integer> res=new ArrayList<>();
    int[] visited=new int[adjList.size()+1];
    Queue<Integer> q=new LinkedList<>();
    q.add(6);
    visited[6]=1;
    while(!q.isEmpty()){
      int ele=q.poll();
      res.add(ele);
      for(int i=0;i<adjList.get(ele).size();i++){
        int val=adjList.get(ele).get(i);
        if(visited[val]!=1){
          q.add(val);
          visited[val]=1;
        }
      }
    }
    return res;
  }
  public static void main(String[] args) {
    BFS g=new BFS();
    g.addEdge(1, 2);
    g.addEdge(1,6);
    g.addEdge(2,3);
    g.addEdge(2,4);
    g.addEdge(6,7);
    g.addEdge(6,9);
    g.addEdge(4, 5);
    g.addEdge(5, 8);
    g.addEdge(7,8);
    g.printGraph();
    System.out.println(g.bfs());
  }
}
