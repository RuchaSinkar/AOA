import java.util.*;
public class Floyd{
static int V;
static int[][]G;
static int[][]D;
static int[][]P;
static int INF = 9999;
public static void readGraph(Scanner sc){
  for(int i=0;i<V;i++){
    for(int j=0;j<V;j++){
      G[i][j]=sc.nextInt();
    }
  }
}
public static void displayGraph(){
  for(int i=0;i<V;i++){
    for(int j=0;j<V;j++){
      System.out.print(G[i][j]+"\t");
    }System.out.println();
  }
}
public static void initialize(){
  for(int i=0;i<V;i++){
    for(int j=0;j<V;j++){
      if(i==j){
        D[i][j]=0;
        P[i][j]=-1;
      }
      else if(G[i][j]==0){
        D[i][j]=INF;
        P[i][j]=-1;
      }
      else{
        D[i][j]=G[i][j];
        P[i][j]=i;
      }
    }
  }
}
public static void floyd(){
  for(int k=0;k<V;k++){
    for(int i=0;i<V;i++){
      for(int j=0;j<V;j++){
        if(D[i][k]+D[k][j]<D[i][j]){
	  D[i][j]=D[i][k]+D[k][j];
          P[i][j]=P[k][j];
        }
      }
    }
    System.out.println("\nAfter k="+k+"\nD: \n");
      display(D);
      System.out.println("P:\n");
      display(P);
  }
}
public static void display(int num[][]){
  for(int i=0;i<V;i++){
    for(int j=0;j<V;j++){
      System.out.print(num[i][j]+"\t");
    }System.out.println();
  }
}
public static void printPath(int u,int v){
  if(u==v){
    System.out.print(u);
  }
  else if(P[u][v]==-1) System.out.println("No path exist");
  else{
    printPath(u,P[u][v]);
    System.out.print("-->"+v);
  }
}
public static void main(String args[]){
  Scanner sc=new Scanner(System.in);
  System.out.println("Enter the number of vertices: ");
  V=sc.nextInt();
  G=new int[V][V];
  D=new int[V][V];
  P=new int[V][V];
  readGraph(sc);
  displayGraph();
  initialize();
  floyd();
  for(int i=0;i<V;i++){
    for(int j=0;j<V;j++){
      if(i==j) continue;
      System.out.println("\nPath from: "+i+" to "+j+" is: ");
      printPath(i,j);
    }
    System.out.println();
  }
}
}
/*
int D[V][V],P[V][V],G[V][V]

initialize(){
  for(int i=0;i<V;i++){
    for(int j=0;j<V;j++){
      if(G[i][j]!=0){
	D[i][j]=INF;
	P[i][j]=-1;
      }
      else if(i==j){
	D[i][j]==0;
	P[i][j]=-1;
      }
      else{
	D[i][j]=G[i][j];
	P[i][j]=i;
      }
    }
  }
}
floyd(){
  for(int k=0;k<V;K++){
    for(int i=0;i<V;i++){
      for(int j=0;j<V;j++){
	if(D[i][j]!=0 && D[i][k]+D[k][j]<D[i][j]){
	  D[i][j]=D[i][k]+D[k][j];
	  P[i][j]=P[k][j];
        }
      }
    }
    print D, P;
  }
}
printPath(int u,int v){
  if(u==v)System.out.print(u);
  else if(P[u][v]==-1)System.out.println("Path not found");
  else{
    printPath(i,P[u][v]);
    System.out.print("-->"+v);
  }
}



*/





















