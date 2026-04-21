#include <stdio.h>
int main()
{
	int n,sum,i,f;

	while(true)
	{
		scanf("%d",&n);
		if(n==-1) break;
		sum=0;

		for(i=1;i<=n/2;i++)
		{
			if(n%i==0)
			{
				sum=sum+i;
				f=i;
			}
		}

		if(sum==n)
		{
			printf("%d = ",n);
			for(i=1;i<=n/2;i++)
			{
				if(n%i==0)
				{
					printf("%d ",i);
					if(i!=f)
						printf("+ ");
				}
			}
			printf("\n");
		}
		else 
			printf("%d is NOT perfect.\n",n);
	}
}