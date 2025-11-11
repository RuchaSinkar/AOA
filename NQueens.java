import java.util.*;
public class NQueens{
static int n,totalCall=0,cnt=0;
static int[]x;
public static int place(int k,int i){
  for(int j=1;j<=k-1;j++){
    if(x[j]==i || (Math.abs(x[j]-i) == Math.abs(j-k))){
	return 0;
    }
  }
  return 1;
}
public static void display2d(){
  System.out.println("Matrix: ");
  for(int i=1;i<=n;i++){
    for(int j=1;j<=n;j++){
      if(x[i]==j)
      System.out.print("Q\t");
      else System.out.print("--\t");
    }System.out.println();
    
  }
}
public static void display(){
  cnt+=1;
  System.out.println("Solution: "+cnt);
  System.out.print("x[]: ");
  for(int i=1;i<=n;i++){
    System.out.print(x[i]+"\t");
  }
  System.out.println();
}
public static void nqueen(int k,int n){
  totalCall++;
  for(int i=1;i<=n;i++){
    if(place(k,i)==1){
      x[k]=i;
      if(k==n){
        display();
        display2d();
      }
      else nqueen(k+1,n);
    }
  }
}
public static void main(String args[]){
  Scanner sc=new Scanner(System.in);
  System.out.println("Enter the number of queens: ");
  n=sc.nextInt();
  x=new int[n+1];
  nqueen(1,n);
}
}

/*
int x[n+1];
int place(int k,int i){
  for(int j=1;j=k-1;j++){
    if(x[j]==i || Math.abs(x[j]-i) == Math.abs(j-k)){
      return 0;
    }
  }return 1;
}

void nqueen(int k,int n){
  total++;
  for(int i=1;i<=n;i++){
    if(place(k,i)==1){
      x[k]=i;
      if(k==n) System.out.println("Found");
      else nqueen(k+1,n);
    }
  }
}

void print(){
for(int i=1;i<=n;i++){
  for(int j=1;j<=n;j++){
    if(x[i]==j)System.out.print("Q\t");
    else System.out.print("--\t");
  }System.out.println();
}System.out.println();
for(int i=1;i<=n;i++){
   System.out.print(x[i]+" ");
 }System.out.println();
}
*/























