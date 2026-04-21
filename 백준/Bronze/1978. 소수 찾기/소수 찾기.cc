#include <stdio.h>
#include <math.h>
int main()
{
	int i,j,n,t;
	int cnt=0;
	scanf("%d",&n);
	
	for(i=0;i<n;i++)
	{
		scanf("%d",&t);
		for(j=2;j<t;j++)
		{
			if(t%j==0)
				break;
		}
		if(j==t)
			cnt++;
	}
			printf("%d ",cnt);
}
