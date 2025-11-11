import java.util.*;
public class Knapsack{
static int W;
static int n;
static int w[];
static int v[];
static int V[][];
static char keep[][];
static int taken[];
public static void knap(){
  for(int i=0;i<=n;i++){
    V[i][0]=0;
  }
  for(int i=0;i<=W;i++){
    V[0][i]=0;
  }
  for(int i=1;i<=n;i++){
    for(int j=1;j<=W;j++){
      if(w[i]<=j){
	if(V[i-1][j]<V[i-1][j-w[i]]+v[i]){
	  V[i][j]=V[i-1][j-w[i]]+v[i];
	  keep[i][j]='y';
        }
	else{
	  V[i][j]=V[i-1][j];
	  keep[i][j]='n';
	}
      }
      else{
        V[i][j]=V[i-1][j];
        keep[i][j]='n';
      }
    }
  }
}
public static void print(){
  System.out.println();
  System.out.print("\t\t");
  for(int i=0;i<=W;i++){
    System.out.print(i+"\t");
  }System.out.println();
  for(int i=0;i<=n;i++){
    System.out.print("w="+w[i]+"\t");
    System.out.print("v="+v[i]+"\t");
    for(int j=0;j<=W;j++){
      System.out.print(V[i][j]+"\t");
    } System.out.println();
  }

}
public static void printKeep(){
  int remW=W;
  for(int i=n;i>0;i--){
    if(remW>0 && keep[i][W]=='y'){
	remW=remW-w[i];
        taken[i]=1;
    }
  }
  System.out.println();
  for(int i=0;i<=n;i++){
  System.out.print("v="+v[i]+"\t");
  System.out.print("w="+w[i]+"\t");
    for(int j=0;j<=W;j++){
      if(keep[i][j]=='n' || keep[i][j]=='y')
      System.out.print(keep[i][j]+"\t");
      else System.out.print("--\t");
    }
    System.out.println();
  }
  System.out.println();
  for(int i=1;i<=n;i++){
    if(taken[i]==1){
      System.out.println("Object "+i+" Weight w="+w[i]+" Profit v="+v[i]);
    }
  
  }
  System.out.println("Maximum weight: "+V[n][W]);
  for(int i=1;i<=n;i++)System.out.print(taken[i]+" ");
}
public static void main(String args[]){
  Scanner sc=new Scanner(System.in);
  System.out.println("Enter the capacity: ");
  W=sc.nextInt();
  System.out.println("Enter the number of items: ");
  n=sc.nextInt();
  w=new int[n+1];
  v=new int[n+1];
  V=new int[n+1][W+1];
  keep=new char[n+1][W+1];
  taken=new int[n+1];
  System.out.println("Enter the weights: ");
  for(int i=1;i<=n;i++){
    w[i]=sc.nextInt();
  }
  System.out.println("Enter the profits: ");
  for(int i=1;i<=n;i++){
    v[i]=sc.nextInt();
  }
  knap();
  print();
  printKeep();
  
}
}






















