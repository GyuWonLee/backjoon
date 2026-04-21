maxN = 0;
for i in range(1, 10):
    num = int(input())
    if maxN < num:
        maxN = num
        index = i

print(maxN)
print(index)
