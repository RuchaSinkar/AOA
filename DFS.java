import java.util.*;

public class DFS{
static int V;
static int G[][];
static int visited[];
static int stack[];
static int top=-1;
public static boolean isEmpty(){
  return top==-1;
} 
public static void push(int x){
  if(top==V-1) return;
  ++top;
  stack[top]=x;
}
public static int pop(){
  if(isEmpty()) return -1;
  int x=stack[top];
  top--;
  return x;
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
public static void initialize(){
  for(int i=0;i<V;i++){
    visited[i]=0;
  }
}
public static void dfs(int start){
  visited[start]=1;
  push(start);
  int v;
  while((v=pop())!=-1){
    System.out.print(v+"\t");
    for(int i=0;i<V;i++){
    if(G[v][i]!=0 && visited[i]==0){
	visited[i]=1;
	push(i);
    }
   }
  }
}
public static void main(String args[]){
  Scanner sc=new Scanner(System.in);
  System.out.println("Enter the number of vertices: ");
  V=sc.nextInt();
  G=new int[V][V];
  visited=new int[V];
  stack=new int[V];
  readGraph(sc);
  printGraph();
  System.out.println("Enter the starting vertex: ");
  int start=sc.nextInt();
  initialize();
  System.out.println("DFS traversal: ");
  dfs(start);
}
}




*/

import java.util.*;
public class DFS{  
static int stack[],queue[];
static int top=-1,front=-1,rear=-1;
static int g[][];
static visited[];
static int n;
public static boolean isEmpty(){
  return top==-1;
}
public static void push(int x){
  if(top==n-1)return;
  ++top;
  stack[top]=x;
}
public static int pop(){
  if(isEmpty())return -1;
  int x=stack[top];
  top--;
  return x;
}
public static void enqueue(int x){
  if(rear==n-1) return;
  if(front==-1)front=0;
  ++rear;
  queue[rear]=x;
}
public static int dequeue(){
  if((rear==-1 && front==-1)) return -1;
  int x=queue[front];
  front++;
  if(front>rear) front=rear=-1;
  return x;
}
public static void main(String args[]){
  Scanner sc=new Scanner(System.in);
  System.out.println("Enter the number of vertices: ");
  n=sc.nextInt();
  System.out.println("Enetr the adjacencey matrix: ");
  for(int i=0;i<n;i++){
    for(int j=0;j<n;j++){
	g[i][j]=sc.nextInt();
    }
  }
  int x;
  for(int i=0;i<n;i++) visited[i]=0;
  System.out.println("Enetr the start vertex: ");
  int start=sc.nextInt();
  //push(start);
  enqueue(start);
  visited[start]=1;
  while((x=dequeue())!=-1){
    System.out.print(x);
    for(int i=0;i<n;i++){
	if(g[x][i]!=0 && visited[i]==0){
	  visited[i]=1;
	  enqueue(i);
        }
    }
  }
}
}























