#include <stdio.h>
int main()
{
	int n;
	int A,B,C;
	scanf("%d",&n);
	A=n/300;
	n=n%300;
	B=n/60;
	n=n%60;
	C=n/10;
	n=n%10;
	if(n!=0)
		printf("-1");
	else
		printf("%d %d %d",A,B,C);
}
	