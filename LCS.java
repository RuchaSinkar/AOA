import java.util.*;
public class LCS{
static String X;
static String Y;
static int m,n;
static char b[][];
static int c[][];
public static void lcs(){
  for(int i=0;i<=m;i++){
    c[i][0]=0;
  }
  for(int j=0;j<=n;j++){
    c[0][j]=0;
  }
  for(int i=1;i<=m;i++){
    for(int j=1;j<=n;j++){
      if(X.charAt(i-1)==Y.charAt(j-1)){
	c[i][j]=c[i-1][j-1]+1;
	b[i][j]='d';
      }
      else if(c[i-1][j]>=c[i][j-1]){
        c[i][j]=c[i-1][j];
	b[i][j]='u';
      }
      else{
        c[i][j]=c[i][j-1];
        b[i][j]='l';
      }
    }
  }
}
public static void printLcs(int i,int j){
  if(i==0 || j==0) return;
  else if(b[i][j]=='d'){
    printLcs(i-1,j-1);
    System.out.print(X.charAt(i-1));
  }
  else if(b[i][j]=='u') printLcs(i-1,j);
  else if(b[i][j]=='l') printLcs(i,j-1);
}
public static void printTable(){
  System.out.println();
  System.out.print("\t\t");
  for(int i=0;i<n;i++){
    System.out.print(Y.charAt(i)+"\t");
  }System.out.println();
  for(int i=0;i<=m;i++){
    if(i==0)System.out.print("\t");
    else System.out.print(X.charAt(i-1)+"\t");
    for(int j=0;j<=n;j++){
      System.out.print(c[i][j]+"\t");
    }
    System.out.println();
  }System.out.println();
  for(int i=0;i<=m;i++){
    for(int j=0;j<=n;j++){
      if(b[i][j]=='u' || b[i][j]=='l' || b[i][j]=='d')System.out.print(b[i][j]+"\t");
      else System.out.print("--\t");
    }System.out.println();
  }
}
public static void main(String args[]){
  Scanner sc=new Scanner(System.in);
  System.out.println("Enter string 1: ");
  X=sc.nextLine();
  System.out.println("Enter string 2: ");
  Y=sc.nextLine();
  m=X.length();
  n=Y.length();
  b=new char[m+1][n+1];
  c=new int[m+1][n+1];
  lcs();
  printLcs(m,n);
  printTable();
}
}
/*
m=X.length() n=Y.length()
b[m+1][n+1]  c[m+1][n+1]
for(int i=0;i<=m;i++){
  b[i][0]=0;
}
for(int i=0;i<=n;i++){
  b[0][i]=0;
}
for(int i=1;i<=m;i++){
  for(int j=1;j<=n;j++){
    if(X.charAt(i)==Y.charAt(j)){
	b[i][j]=b[i-1][j-1];
	c[i][j]='d';
    }
    else if(b[i-1][j]>=b[i][j-1]){
        b[i][j]=b[i-1][j];
	c[i][j]='u';
    }
    else{
	b[i][j]=b[i][j-1];
	c[i][j]='l';
    }
  }
}

printPath(int i,int j){
  if(i==0 || j==0) return;
  else if(c[i][j]=='d'){
	printPath(i-1,j-1);
	System.out.print(X.charAt(i-1)+"\t");
  }
  else if(c[i][j]=='u') printPath(i-1,j);
  else printPath(i,j-1);
}

printtable(){
  for(int i=0;i<=n;i++){
    if(i==0)System.out.print("\t");
    else System.out.print(X.charAt(i-1)+"\t");
    for(int j=0;j<=m;j++){
	System.out.println(b[i][j]+"\t");
    }
  }
}

*/














