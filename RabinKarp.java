import java.util.*;
public class RabinKarp{
static String P;
static String T;
static int total=0;
public static void rabin(int n,int m){
  int q=13;
  int d=256;
  int p=0,t=0;
  int h=(int)(Math.pow(d,n-1)%q);
  for(int i=0;i<n;i++){
    p=(p*d+(P.charAt(i)))%q;
    t=(t*d+(T.charAt(i)))%q;
  }
  
  System.out.println("p: "+p+" t: "+t+" h: "+h);
  for(int s=0;s<=m-n;s++){
    if(p==t){
      boolean isSame=true;
      System.out.println("call"+s);
      for(int k=0;k<n;k++){
         if(P.charAt(k)!=T.charAt(k+s))
            isSame=false;
            break;
      }
      if(isSame){
        System.out.println("Found at: "+s);
        total++;
      }
    }
    if(s<m-n){
      t=(d*(t-(T.charAt(s)*h))+T.charAt(s+n))%q;
      if(t<0) t+=q;
    }
  }
}
public static void main(String args[]){
  Scanner sc=new Scanner(System.in);
  System.out.println("Enter the pattern string: ");
  P=sc.nextLine();
  System.out.println("Enter the text string: ");
  T=sc.nextLine();
  int n=P.length();
  int m=T.length();
  rabin(n,m);
}
}

String P,T
m=P.length
n=T.length
int p=0,t=0;
int q=13;
int d=256;
int h=(int)(Math.pow(d,m-1)%q);
for(int i=0;i<m;i++){
  p=(d*p+P.charAt(i))%q;
  t=(d*t+T.charAt(t))%q;
}
for(int s=0;s<=n-m;s++){
  if(t==p){
    boolean isSame=true;
    for(int i=0;i<m;i++){
      if(T.charAt(i+s)!=P.charAt(i)){
	isSame=false;
	break;
      }
    }if(isSame)System.out.println("Found at "+s);
  }
  if(s<n-m){
   t=(d*(t-T.charAt(s)*h)+T.charAt(s+m))%q;
   if(t<0)t+=q;
}

/*

P[n] n=Pat.length() m=Text.length();
lps(){
  int len=0;
  int i=1;
  P[0]=0;
 while(i<n){
  if(Pat.charAt(i)==Pat.charAt(len)){
    len++;
    P[i]=len;
    i++;
  }
  else if(len!=0){
    len=P[len-1];
  }
  else if(len==0){
    P[i]=0;
    i++;
  }
 }
}

kmp(){
  int i=0,j=0;//i->m,j->n
  while(i<m && j<n){
    if(Pat.charAt(j)==Text.charAt(i)){
	i++;
	j++;
	if(j==n){
	  System.out.println("Found at: "+(i-j));
	  j=P[j-1];
        }
    }
    else if(Pat.charAt(j)!=Text.charAt(i) && j!=0){
	j=P[j-1];
    }
    else{
        i++;
    }
  }
}
*/

