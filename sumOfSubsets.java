import java.util.*;
public class SumOfSubsets{
static int m,n,totalCalls=0,cnt=0;
static int []w;
static int []x;
public static void sos(int k,int s,int r){
  totalCalls++;
  x[k]=1;
  if(w[k]+s==m){
    display(k);
  }
  else if(w[k]+w[k+1]+s<=m){
    sos(k+1,s+w[k],r-w[k]);
  }
  if(s+r-w[k]>=m && s+w[k+1]<=m){
    x[k]=0;
    sos(k+1,s,r-w[k]);
  }
}
public static void display(int k){
  cnt+=1;
  System.out.println("Solution: "+cnt);
  System.out.print("x[]: { ");
  for(int i=0;i<=k;i++){
    if(x[i]==1) System.out.print(x[i]+"\t");
    else System.out.print(0+"\t");
  }
  if(k<n){
    for(int i=k+1;i<n;i++){
      System.out.print(0+"\t");
    }
  }
  System.out.print("}");
  System.out.println();
  System.out.println("Subset: { ");
  for(int i=0;i<=k;i++){
    if(x[i]==1){
      System.out.print(w[i]+"\t");
    }
  }System.out.print("}");
  System.out.println();
}
public static void main(String args[]){
  Scanner sc=new Scanner(System.in);
  System.out.println("Enter the target sum: ");
  m=sc.nextInt();
  System.out.println("Enter the number of elements in set: ");
  n=sc.nextInt();
  w=new int[n];
  x=new int[n];
  int r=0;
  System.out.println("Enter the elements: ");
  for(int i=0;i<n;i++){
    w[i]=sc.nextInt();
    r+=w[i];
  }
  sos(0,0,r);
  System.out.println("Total calls: "+totalCalls);
}
}

/*

x[n],w[n],total=0;
sos(int k,int s,int r){
  total++;
  x[k]=1;
  if(w[k]+s==m){
    System.out.println("Found");
  }
  else if(w[k]+w[k+1]+s<=m){
    sos(k+1,w[k]+s,r-w[k]);
  }
  if(r+s-w[k]>=m && w[k+1]+s<=m){
    x[k]=0;
    sos(k+1,s,r-w[k]);
  }
}

print(int k){
  for(int i=0;i<=k;i++){
    System.out.print(x[i]+"\t");
  }
  if(k<n){
    for(int i=k+1;i<n;i++){
	System.out.print(0+"\t");
    }
  }
}



*/























