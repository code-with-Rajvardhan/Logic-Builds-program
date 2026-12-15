#include<stdio.h>
#include<stdlib.h>
//////////////////////////////////////////////////////////////////////////////////////////////////////////////////
//
//  Function Name: Display
//  Description  : Write a recursive program which display number of stars & Digits (5 * 4 *).
//  Input        : Integer
//  Output       : Special Symbol & Digits
//  Date         : 09/12/2026
//  Author       : Rajvardhan jalandar ghorpade
//
//////////////////////////////////////////////////////////////////////////////////////////////////////////////////

void Display(int iNO)
{

    if(iNO >= 1)
    {
        printf("%d\t*\t", iNO);
        iNO--;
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