#include <stdio.h>
int main()
{
	int m,n,i;
	int sum = 0;
	int min = -1;
	int idx = 1;

	scanf("%d %d",&m,&n);

	while(idx*idx <= n)
	{
		if(idx*idx >=m && idx * idx <= n)
		{
			sum = sum + idx * idx;
			if(min == -1)
				min =idx * idx;
		}
		idx++;
	}
	if(sum == 0)
		printf("-1");
	else
		printf("%d\n%d",sum,min);
}