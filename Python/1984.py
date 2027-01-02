T = int(input())

for i in range(1,T+1):
    N = list(map(int,input().split()))
    max = N[0]
    min = N[0]
    TFx = False
    TFn = False

    hap = 0
    for j in range(len(N)-1):
        if(max < N[j+1]):
            max = N[j+1]
        elif(min > N[j+1]):
            min = N[j+1]

    for j in range(len(N)):
        if(N[j] == max and TFx == False):
            TFx = True
            continue
        elif(N[j] == min and TFn == False):
            TFn = True
            continue
        hap += N[j]

    print("#" + str(i) + " " + str(int(hap/(len(N)-2) + 0.5)))
