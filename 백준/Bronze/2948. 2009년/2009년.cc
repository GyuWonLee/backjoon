#include <stdio.h>
int main()
{
	int d,m;
	int sum = 0;
	int i;
	int day[13]={0,31,28,31,30,31,30,31,31,30,31,30,31};
	char week[9][12] = {"Wednesday","Thursday","Friday","Saturday","Sunday","Monday","Tuesday"};
	scanf("%d %d",&d,&m);

	for(i=1;i<m;i++)
		sum+=day[i];

	sum+=d;

	printf("%s\n",week[sum%7]);
}