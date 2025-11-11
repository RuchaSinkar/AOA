import java.util.*;
public class KMP{
static String Pat;
static String Text;
static int n;
static int m;
static int P[];
public static void lps(){//Pat=>n Text=>m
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
    else{
      len=0;
      P[i]=0;
      i++;
    }
  }
}
public static void kmp(){
  int i=0,j=0;//i=m,j=n
  lps();
  while(i<m && j<n){
    if(Pat.charAt(j)==Text.charAt(i)){
	i++;
	j++;
	if(j==n){
	System.out.println("Found at "+(i-j));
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
public static void main(String args[]){
  Scanner sc=new Scanner(System.in);
  System.out.println("Enter the pattern string: ");
  Pat=sc.nextLine();
  System.out.println("Enter the text string: ");
  Text=sc.nextLine();
  n=Pat.length();
  m=Text.length();
  P=new int[n];
  lps();
  kmp();
}
}