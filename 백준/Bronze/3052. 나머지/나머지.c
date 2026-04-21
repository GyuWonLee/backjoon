#include <stdio.h>
int main(){
    int i,num,n=0;
    int rest[42]={0};
    for(i=0;i<10;i++){
        scanf("%d",&num);
        rest[num%42]++;
    }
    for(i=0;i<42;i++)
        if(rest[i]!=0) n++;
    printf("%d",n);
    return 0;
}



