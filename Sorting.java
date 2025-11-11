import java.util.*;
public class Sorting{
static int A[];
static int n;
static int B[];
public static void insertionSort(){
  
  for(int j=1;j<n;j++){
    int i=j-1;
    int key=A[j];
    while(i>-1 && key<A[i]){
      A[i+1]=A[i];
      i=i-1;
     }
    A[i+1]=key;
  }
}
public static void selectionSort(){
  for(int i=0;i<n;i++){
    int key=i;
    for(int j=i+1;j<n;j++){
      if(A[j]<A[key]){
        key=j;
      }
    }
   int temp=A[i];
   A[i]=A[key];
   A[key]=temp;
  }

}

public static int partition(int p,int r){
  int pivot=A[r];
  int i=p-1;
  for(int j=p;j<r;j++){
    if(A[j]<=pivot){
      i++;
      int temp=A[i];
      A[i]=A[j];
      A[j]=temp;
    }
    
  }
  int temp=A[r];
  A[r]=A[i+1];
  A[i+1]=temp;
  return i+1;
}
public static void quickSort(int p,int r){
  if(p<r){
    int q=partition(p,r);
    quickSort(p,q-1);
    quickSort(q+1,r);
  }
}
public static void mergeSort(int low,int mid,int high){
  
  int i=low,j=mid+1,k=low;
  while(i<=mid && j<=high){
    if(A[i]<=A[j]){
      B[k++]=A[i++];
    }
    else{
      B[k++]=A[j++];
    }
  }
  if(i>mid){
    for(int a=j;a<=high;a++){
      B[k++]=A[a];
    }
  }
  else{
    for(int a=i;a<=mid;a++){
      B[k++]=A[a];
    }
  }
  for(int a=low;a<=high;a++){
    A[a]=B[a];
  }
}
public static void merge(int low,int high){
  if(low<high){
    int mid=(low+high)/2;
    merge(low,mid);
    merge(mid+1,high);
    mergeSort(low,mid,high);
  }
}
public static void main(String args[]){
  Scanner sc=new Scanner(System.in);
  System.out.println("Enter the number of elements: ");
  n=sc.nextInt();
  A=new int[n];
  B=new int[n];
  System.out.println("Enter the elements: ");
  for(int i=0;i<n;i++){
    A[i]=sc.nextInt();
  }
  //insertionSort();
  //selectionSort();
  //quickSort(0,n-1);
  merge(0,n-1);
  for(int i=0;i<n;i++) System.out.print(A[i]+"\t");
}
}



























