#include <stdio.h>
int main()
{
	int a,b,c,n;
	a=0,b=1,c=1;
	scanf("%d",&n);
	n--;

	while(n--)
	{
		c=a+b;
		a=b;
		b=c;
	}
	printf("%d",c);
}