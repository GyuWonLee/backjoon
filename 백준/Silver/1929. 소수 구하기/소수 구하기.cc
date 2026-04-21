#include <stdio.h>
#include <math.h>
int main()
{
	int m,n,i,j;
	scanf("%d %d",&n,&m);
	for(i=n;i<=m;i++)
	{
		for(j=2;j<=(int)sqrt((double)i);j++)
		{
			if(i%j==0)
				break;
		}
		if(i!=1 && (int)sqrt((double)i)+1==j)
			printf("%d\n",i);
	}
}