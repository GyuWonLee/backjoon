test=[]

test_count=int(input())

for i in range (test_count):
    test.append(list(map(int,input().split())))

for i in range(test_count):
    sum=0
    average=0
    student=0
    
    for j in range(1, len(test[i])):
        sum+=test[i][j]
    average=sum/test[i][0]
    
    for j in range(1, len(test[i])):
        if (test[i][j]>average):
            student+=1
    good_student=student/test[i][0]*100 
    
    print("%.3f" %good_student,end='')
    print("%")
