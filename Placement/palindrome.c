#include<stdio.h>
int main() {
    int x,mod,opr,num=0;
    scanf("%d",&x);

    int real = x;

    while(x!=0){
        mod = x%10;
        opr = num*10+mod;
        x = x/10;
    }

    printf("%d",opr);
}