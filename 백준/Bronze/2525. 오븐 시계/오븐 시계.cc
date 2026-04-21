#include <stdio.h>
int main()
{
	int h,m,k;
	scanf("%d %d %d",&h,&m,&k);
	m = m+k;
	h = h+(m/60);
	m = m%60;
	h = h%24;

	printf("%d %d",h,m);

	return 0;
}
