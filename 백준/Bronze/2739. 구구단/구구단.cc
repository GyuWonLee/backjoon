#include <stdio.h>
int main()
{
	int i,j,n;
	
	scanf("%d",&n);

	for (i =1 ;i <= 9; i++)
	{
		for (j=n; j<=n  ; j++)
		{
			printf("%d * %d = %d", j, i, j*i);
		}
		printf("\n");
	}
	return 0;
}