/*#include <stdio.h>
#include <stdlib.h>
#define MAX 10
int V,E=0,totalCost=0;
int G[MAX][MAX];
int parent[MAX],rank[MAX];
struct edge{
   int u,v,w; 
};
struct edge edgetable[10];
void readGraph(){
  printf("\nEnter the adjacency matrix: \n");
  for(int i=0;i<V;i++){
    for(int j=0;j<V;j++){
      scanf("%d",&G[i][j]);
      if(G[i][j]!=0 && i<j) E++;
    }
  }
}
void displayGraph(){
  printf("\nAdjacency matrix: \n");
  for(int i=0;i<V;i++){
    for(int j=0;j<V;j++){
      printf("%d\t",G[i][j]);
    }printf("\n");
  }
}
void createEdgeTable(){
    int k=0;
    for(int i=0;i<E;i++){
        for(int j=0;j<E;j++){
            if(G[i][j]!=0 && i<j){
                edgetable[k].u=i;
                edgetable[k].v=j;
                edgetable[k].w=G[i][j];
                k++;
            }
        }
    }
}
void displayEdgeTable(){
    for(int i=0;i<E;i++){
        printf("%d to %d: %d\n",edgetable[i].u,edgetable[i].v,edgetable[i].w);
    }
    printf("\n");
}
void bubbleSort(){
    
    for(int i=0;i<E-1;i++){
        for(int j=0;j<E-i-1;j++){
            if(edgetable[j].w>edgetable[j+1].w){
                struct edge temp=edgetable[j];
                edgetable[j]=edgetable[j+1];
                edgetable[j+1]=temp;
            }
        }
    }
}
void makeSet(int u){
    parent[u]=u;
    rank[u]=0;
}
int findSet(int u){
    if(parent[u]!=u){
        parent[u]=findSet(parent[u]);
    }
    return parent[u];
}
void link(int x,int y){
    if(rank[x]>rank[y]){
        parent[y]=x;
    }
    else{
        parent[x]=y;
        if(rank[x]==rank[y]){
            rank[y]++;
        }
    }
}
void unionOp(int x,int y){
    link(findSet(x),findSet(y));
}
void main(){
     printf("Enter the number of vertices: ");
     scanf("%d",&V);
     readGraph();
     displayGraph();
     for(int i=0;i<V;i++){
         makeSet(i);
     }
     createEdgeTable();
     printf("\nCreating edge table: \n");
     displayEdgeTable();
     printf("\nAfter sorting, edgetable: \n");
     bubbleSort();
     displayEdgeTable();
     for(int i=0;i<E;i++){
         if(findSet(edgetable[i].u)!=(findSet(edgetable[i].v))){
             unionOp(edgetable[i].u,edgetable[i].v);
             totalCost+=edgetable[i].w;
         }
         printf("\n%d --> %d: %d\n",edgetable[i].u,edgetable[i].v,edgetable[i].w);
     }
     printf("\nTotal cost: "+totalCost);
   }
*/
#include <stdio.h>
#include <stdlib.h>
#define MAX 10
int V,E=0;
int totalCost=0,cost=0;
int G[MAX][MAX];
int parent[MAX],rank[MAX];
struct edge{
    int u,v,w;
};
struct edge edgetable[10];
void readGraph(){
    for(int i=0;i<V;i++){
        for(int j=0;j<V;j++){
            scanf("%d",&G[i][j]);
            if(G[i][j]!=0 && i<j) E++;
        }
    }
}
void displayGraph(){
    for(int i=0;i<V;i++){
        for(int j=0;j<V;j++){
            printf("%d\t",G[i][j]);
        }printf("\n");
    }printf("\n");
}
void initialize(int x){
    parent[x]=x;
    rank[x]=0;
}
void createEdgetable(){
    int k=0;
    for(int i=0;i<E;i++){
        for(int j=0;j<E;j++){
            if(G[i][j]!=0 && i<j){
            edgetable[k].u=i;
            edgetable[k].v=j;
            edgetable[k].w=G[i][j];
            k++;
        }
        }
    }
}
void displayEdgetable(){
    printf("\nEdgetable: \n");
    for(int i=0;i<E;i++){
        printf("(%d,%d)=>%d\n",edgetable[i].u,edgetable[i].v,edgetable[i].w);
    }
}
void bubbleSort(){
    for(int i=0;i<E-1;i++){
        for(int j=0;j<E-i-1;j++){
            if(edgetable[j].w>edgetable[j+1].w){
                struct edge temp=edgetable[j];
                edgetable[j]=edgetable[j+1];
                edgetable[j+1]=temp;
            }
        }
    }
}
int findSet(int x){
    if(parent[x]!=x){
        parent[x]=findSet(parent[x]);
    }
    return parent[x];
}
void link(int x,int y){
    if(rank[x]>rank[y]){
        parent[y]=x;
    }
    else{
        parent[x]=y;
        if(rank[x]==rank[y]){
            rank[y]++;
        }
    }
}
void unionOp(int x,int y){
    link(findSet(x),findSet(y));
}
int main(){
    printf("Enter the number of vertices: ");
    scanf("%d",&V);
    printf("Enter adjacency matrix: \n");
    readGraph();
    printf("Adjacency matrix: \n");
    for(int i=0;i<V;i++){
        initialize(i);
    }
    createEdgetable();
    displayEdgetable();
    printf("After sorting: ");
    bubbleSort();
    printf("\n");
    displayEdgetable();
    for(int i=0;i<V;i++){
        if(findSet(edgetable[i].u)!=findSet(edgetable[i].v)){
            unionOp(edgetable[i].u,edgetable[i].v);
            cost+=edgetable[i].w;
            totalCost+=edgetable[i].w;
        }
        if(cost!=0){
        printf("(%d,%d) has cost %d\n",edgetable[i].u,edgetable[i].v,cost);
        cost=0;
        }
    }
    printf("Total Cost: %d"+totalCost);
    return 0;
}