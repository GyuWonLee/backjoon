a, b, c = map(int, input("").split())

if a == b == c:
    print("%d" % (10000+(a)*1000))
elif a == b or a == c:
    print("%d" % (1000+(a)*100))
elif b == c:
    print("%d" % (1000+(b)*100))
else:
    print(max(a,b,c)*100)

