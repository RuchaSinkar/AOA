import java.util.*;
public class Prims{
static int V,E,front=-1,rear=-1,totalCost=0;
static int INF = 9999;
static int [][]G;
static int []pi;
static int []key;
static int []priority;
static int []queue;
public static void readGraph(Scanner sc){
  System.out.println("Enter the adjacency matrix: ");
  for(int i=0;i<V;i++){
    for(int j=0;j<V;j++){
	G[i][j]=sc.nextInt();
	if(G[i][j]!=0 && i<j)E++;
    }
  }
}
public static void displayGraph(){
  System.out.println("Adjacency matrix: ");
  for(int i=0;i<V;i++){
    for(int j=0;j<V;j++){
       System.out.print(G[i][j]+"\t");
    }System.out.println();
  }
}
public static void initialize(int start){
  for(int i=0;i<V;i++){
    key[i]=INF;
    pi[i]=-1;
  }
  key[start]=0;
}
public static void display(int[]num){
  for(int i=0;i<V;i++){
    System.out.print(num[i]+"\t");
  }
  System.out.println();
}
public static void createQueue(int i){
  if(front==-1)front=0;
  ++rear;
  queue[rear]=i;
  priority[rear]=key[i];
}
public static void displayPQ(){
  if(front==-1 && rear == -1 || front>rear) return;
  System.out.println("Priority Queue: ");
  for(int i=front;i<=rear;i++){
    System.out.print(priority[i]+"\t");
  }System.out.println();
  System.out.println("Queue: ");
  for(int i=front;i<=rear;i++){
    System.out.print(queue[i]+"\t");
  }
}
public static int extractMin(){
  int pos=front;
  int min=priority[front];

  for(int i=front+1;i<=rear;i++){
    if(min>priority[i]){
      pos=i;
      min=priority[i];
    }
  }
  int vertex=queue[pos];
  for(int i=pos;i<rear;i++){
    priority[i]=priority[i+1];
    queue[i]=queue[i+1];
  }
  rear--;
  if(front>rear) front=rear=-1;
  return vertex; 
}
public static int check(int v){
  if(front==-1 || rear==-1)return 0;
  for(int i=front;i<=rear;i++){
    if(queue[i] == v) return 1;
  }
  return 0;
}
public static void relax(int u,int v){
  if(G[u][v]!=0 ){
    if(check(v)==1 && G[u][v]<key[v]){
    key[v]=G[u][v];
    pi[v]=u;
    
    int pos=-1;
    for(int i=front;i<=rear;i++){
      if(queue[i]==v){
        pos=i; break;
      }
    }
    if(pos!=-1){
      priority[pos]=key[v];
    }
   }
  }
}
public static void printPath(int u,int v){
  if(u==v){
    System.out.print(u+"\t");
  }
  else if(pi[v]==-1){
    System.out.println("No path");
  }
  else{
    printPath(u,pi[v]);
    System.out.print("==>"+v);
  }
}

public static void main(String args[]){
  Scanner sc=new Scanner(System.in);
  System.out.println("Enter the number of vertices: ");
  V=sc.nextInt();
  G=new int[V][V];
  pi=new int[V];
  key=new int[V];
  priority=new int[V];
  queue=new int[V];
  readGraph(sc);
  displayGraph();
  System.out.println("Enter the starting vertex: ");
  int start=sc.nextInt();
  initialize(start);
  System.out.println("After initialization: ");
  System.out.println("PI[]: ");
  display(pi);
  System.out.println("Key[]: ");
  display(key);
  for(int i=0;i<V;i++){
    createQueue(i);
  }
  System.out.println("After creating queue: ");
  displayPQ();
  
  while(front!=-1 && rear!=-1){
    int u=extractMin();
    if(u==-1) break;
    System.out.println("After extracting vertex: "+(u));
    displayPQ();
      for(int i=0;i<V;i++)
        relax(u,i);
  }
  
  for(int i=0;i<V;i++){
    if(i==start) continue;
    if(pi[i]!=-1 && key[i]!=INF){ 
      System.out.print("\nEdge from "+i+" to "+pi[i]+" with cost: "+key[i]);
    totalCost+=key[i];
    //printPath(start,i);
    }
  }
  System.out.println("\nTotal cost: "+totalCost);
  System.out.println("\nEdges in mst: "+E);
}
}