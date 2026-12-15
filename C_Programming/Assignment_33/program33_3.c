#include<stdio.h>
#include<stdlib.h>
//////////////////////////////////////////////////////////////////////////////////////////////////////////////////
//
//  Function Name: Display
//  Description  : Write a recursive program which display digits in reverse pattern
//  Input        : Integer
//  Output       : Integer
//  Date         : 09/12/2026
//  Author       : Rajvardhan jalandar ghorpade
//
//////////////////////////////////////////////////////////////////////////////////////////////////////////////////

void Display(int iNO)
{

    if(iNO >= 1)
    {
        printf("%d\t",iNO);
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