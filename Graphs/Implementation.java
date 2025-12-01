import java.util.*;
public class Implementation{
  Map<Integer,List<Integer>> adjList=new HashMap<>();
  // public void addVertex(int vertex){
  //   adjList.putIfAbsent(vertex,new ArrayList<>());
  // }
  public void addEdge(int vertex1,int vertex2){
    adjList.putIfAbsent(vertex1,new ArrayList<>());
    adjList.putIfAbsent(vertex2, new ArrayList<>());
    adjList.get(vertex1).add(vertex2);
    adjList.get(vertex2).add(vertex1);
  }
  public void PrintGraph(){
    for(var val:adjList.keySet()){
      System.out.println(val+":"+adjList.get(val));
    }
  }
  public static void main(String[] args) {
    Implementation graph =new Implementation();
    graph.addEdge(1, 2);
    graph.addEdge(1,3);
    graph.addEdge(2,3);
    graph.PrintGraph();
  }
}