N = int(input())
M = []

for i in range(N):
    M.append(int(input()))
    
sort_M = sorted(M)            

for i in range(N):
    print(sort_M[i])