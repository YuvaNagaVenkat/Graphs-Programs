import java.util.*;
public class DirectedGraph {
  Map<Integer,List<Integer>> adjList=new HashMap<>();
  public void addEdge(int vertex1,int vertex2){
    adjList.putIfAbsent(vertex1,new ArrayList<>());
    adjList.get(vertex1).add(vertex2);
  }
  public void PrintGraph(){
    for(var v:adjList.entrySet()){
      System.out.println(v.getKey()+":"+v.getValue());
    }
  }
  public static void main(String[] args) {
    DirectedGraph g=new DirectedGraph();
    g.addEdge(1, 2);
    g.addEdge(2, 3);
    g.addEdge(1,3);
    g.PrintGraph();
  }
}
