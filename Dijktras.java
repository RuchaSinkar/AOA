import java.util.*;
public class Dijktras{
static int V;
static int G[][];
static int key[],pi[],queue[],priority[];
static int front=-1,rear=-1;
static int INF=999;
static int totalCost=0;
public static void readGraph(Scanner sc){
  System.out.println("Enter the adjacency matrix: ");
  for(int i=0;i<V;i++){
    for(int j=0;j<V;j++){
      G[i][j]=sc.nextInt();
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
public static void createQueue(int i){
  if(front==-1)front=0;
  ++rear;
  queue[rear]=i;
  priority[rear]=key[i];
}
public static int extractMin(){
  int pos=front,min=priority[front];
  for(int i=front+1;i<=rear;i++){
    if(priority[i]<min){
      min=priority[i];
      pos=i;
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
public static int check(int x){
  if((front==-1 && rear==-1) || front>rear) return 0;
  for(int i=front;i<=rear;i++){
    if(queue[i]==x) return 1;
  }return 0;
}
public static void relaxD(int u,int v){
  if(G[u][v]!=0){
  if(check(v)==1 && G[u][v]+key[u]<key[v]){
    key[v]=key[u]+G[u][v];
    pi[v]=u;
    int pos=-1;
    for(int i=front;i<=rear;i++){
      if(queue[i]==v){
	pos=i;
      }
    }
    if(pos!=-1){
      priority[pos]=key[v];
   }
  }
 } 
}
public static void relax(int u,int v){
  if(G[u][v]!=0){
    if(G[u][v]<key[v]){
      key[v]=G[u][v];
      pi[v]=u;
      
      int pos=-1;
      for(int i=front;i<=rear;i++){
        if(queue[i]==v){
          pos=i;
        }
      }
      if(pos!=-1) priority[pos]=key[v];
    }
  }
}
public static void display2d(int k[]){
  for(int i=0;i<V;i++){
    System.out.print(k[i]+"\t");
  }System.out.println();
}
public static void printPath(int u,int v){
  if(u==v){
    System.out.print(u);
  }
  else if(pi[v]==-1) System.out.println("No path exists");
  else{
    printPath(u,pi[v]);
    System.out.print("-->"+v);
  }
}
public static void displayQP(){
  if(front==-1 && rear==-1 || front>rear) return;
  System.out.println("Queue: ");
  for(int i=front;i<=rear;i++){
    System.out.print(queue[i]+"\t");
  }System.out.println();
  System.out.println("Priority: ");
  for(int i=front;i<=rear;i++){
    System.out.print(priority[i]+"\t");
  }System.out.println();
}
public static void main(String args[]){
  Scanner sc=new Scanner(System.in);
  System.out.println("Enter the number of vertices: ");
  V=sc.nextInt();
  G=new int[V][V];
  key=new int[V];
  pi=new int[V];
  queue=new int[V];
  priority=new int[V];
  readGraph(sc);
  displayGraph();
  System.out.println("Enter the start vertex: ");
  int start=sc.nextInt();
  initialize(start);
  System.out.println("After initialization: \nKey: ");
  display2d(key);
  System.out.println("Pi: ");
  display2d(pi);
  
  for(int i=0;i<V;i++){
    createQueue(i);
  }
  displayQP();
  while(front!=-1 && rear!=-1){
    
    int u=extractMin();
    System.out.println("Extraction of u: "+u+"\n");
    displayQP();
    if(u==-1)break;
    for(int i=0;i<V;i++){
      relax(u,i);
      
    }
  }
  for(int i=0;i<V;i++){
    if(start==i)continue;
    //if(key[i]!=INF && pi[i]!=-1){
    //System.out.print("Path from "+start+" to "+i+" is: ");
    //printPath(start,i);
    if(key[i]!=INF && pi[i]!=-1){
      System.out.println("Cost of ("+i+","+pi[i]+") => "+key[i]);
      totalCost+=key[i];
    }
    System.out.println();
   
  }
}
}