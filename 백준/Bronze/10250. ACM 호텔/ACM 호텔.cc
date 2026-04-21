#include <stdio.h>
int main()
{
	int h,w,n,test;
	int ans;
	scanf("%d",&test);
	while(test--)
	{
		scanf("%d %d %d",&h,&w,&n);
		ans=n%h*100;
		if(ans==0)
			ans=h*100-1;
		ans+=(n/h+1);

		printf("%d\n",ans);
	}
}