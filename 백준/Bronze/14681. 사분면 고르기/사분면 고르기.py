x = int(input(""))
y = int(input(""))

if x > 0 and y > 0:
    print("%d" % 1)
elif x < 0 and y > 0:
    print("%d" % 2)
elif x < 0 and y < 0:
    print("%d" % 3)
else:
    print("%d" % 4)