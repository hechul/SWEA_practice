T = int(input())

for i in range(T): # 테스트 케이스 만큼 반복
    word = input()
    words1 = ""
    words2 = ""
    for j in range(len(word)): # 글자 수만큼 반복
        words1 += word[j];
        words2 += word[len(word)-j-1]

    if(words1 == words2):
        print("#" + str(i+1) + " " + str(1))
    else:
        print("#" + str(i+1) + " " + str(0))
