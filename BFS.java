import java.util.*;
public class BFS{
static int V;
static int G[][];
static int visited[];
static int queue[];
static int front=-1,rear=-1;
public static void initialize(){
  for(int i=0;i<V;i++){
    visited[i]=0;
  }
}
public static boolean isEmpty(){
  return front==-1;
}
public static void enqueue(int x){
  if(rear==V-1) return;
  if(isEmpty()) front=0;
  ++rear;
  queue[rear]=x;
  
}
public static int dequeue(){
  if(isEmpty()) return -1;
  int x=queue[front];
  front++;
  if(front>rear)front=rear=-1;
  return x;
}
public static void bfs(int start){
  visited[start]=1;
  enqueue(start);
  int v;
  while((v=dequeue())!=-1){
    System.out.print(v+"\t");
    for(int i=0;i<V;i++){
    if(G[v][i]!=0 && visited[i]==0){
      visited[i]=1;
      enqueue(i);
    }
   }
  }
}
public static void readGraph(Scanner sc){
  System.out.println("Enter the adjacency matrix: ");
  for(int i=0;i<V;i++){
    for(int j=0;j<V;j++){
      G[i][j]=sc.nextInt();
    }
  }
}
public static void printGraph(){
  System.out.println("Adjacency matrix: ");
  for(int i=0;i<V;i++){
    for(int j=0;j<V;j++){
      System.out.print(G[i][j]+"\t");
    }System.out.println();
  }
}

public static void main(String args[]){
  Scanner sc=new Scanner(System.in);
  System.out.println("Enter the number of vertices: ");
  V=sc.nextInt();
  G=new int[V][V];
  queue=new int[V];
  visited=new int[V];
  readGraph(sc);
  printGraph();
  System.out.println("Enter start vertex: ");
  int start =sc.nextInt();
  
  initialize();
  bfs(start);
}
}