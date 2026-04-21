#include <stdio.h>
int main()
{
	int i,t;
	int student[31]={0};
	for(i=0;i<28;i++)
	{
		scanf("%d",&t);
		student[t]=1;
	}
	for(i=1; i<=30; i++)
	{
		if(student[i] == 0)
			printf("%d\n",i);
	}
}
