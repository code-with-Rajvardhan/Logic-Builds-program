#include<stdio.h>
#include<stdlib.h>
//////////////////////////////////////////////////////////////////////////////////////////////////////////////////
//
//  Function Name: Display
//  Description  : Write a recursive program which display number of stars (*).
//  Input        : Integer
//  Output       : Special Symbol
//  Date         : 09/12/2026
//  Author       : Rajvardhan jalandar ghorpade
//
//////////////////////////////////////////////////////////////////////////////////////////////////////////////////

void Display(int iNO)
{
    static int icnt = 1;

    if(icnt <= iNO)
    {
        icnt++;
        printf("*\t");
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