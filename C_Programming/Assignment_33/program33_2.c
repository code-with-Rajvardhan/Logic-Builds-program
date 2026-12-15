#include<stdio.h>
#include<stdlib.h>
//////////////////////////////////////////////////////////////////////////////////////////////////////////////////
//
//  Function Name: Display
//  Description  : Write a recursive program which display Integer till user I/P
//  Input        : Integer
//  Output       : Integer
//  Date         : 09/12/2026
//  Author       : Rajvardhan jalandar ghorpade
//
//////////////////////////////////////////////////////////////////////////////////////////////////////////////////
void Display(int iNO)
{
    static int icnt = 1;

    if(icnt <= iNO)
    {
        printf("%d\t",icnt);
        icnt++;
        Display(iNO);
    }
}

int main()
{
    int iValue = 0;

    printf("enter number :\n");
    scanf("%d",&iValue);
    Display(iValue);

    return EXIT_SUCCESS;
}