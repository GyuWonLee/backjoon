h, m = input().split()
h, m = int(h), int(m);

m1 = m - 45

if (m1 < 0):
    m =m1+ 60;
    h = (h-1)%24;
    print(h,m);
else:
    print(h,m1);
