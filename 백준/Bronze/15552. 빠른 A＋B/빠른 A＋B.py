import sys
N = sys.stdin.readline()
for i in range(int(N)):
    a, b = sys.stdin.readline().rstrip().split(' ')
    print(int(a) + int(b))