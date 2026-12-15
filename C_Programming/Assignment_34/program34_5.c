#include<stdio.h>
#include<stdlib.h>
//////////////////////////////////////////////////////////////////////////////////////////////////////////////////
//
//  Function Name: Display
//  Description  : Write a recursive program which return its product.
//  Input        : Integer
//  Output       : Integer
//  Date         : 09/12/2026
//  Author       : Rajvardhan jalandar ghorpade
//
//////////////////////////////////////////////////////////////////////////////////////////////////////////////////
int Mult(int iNO)
{
     static int iSum = 1; 
    int iDigit = 0;
    
    if (iNO < 0)
    {
        iNO = -iNO;
    }

    if(iNO != 0)
    {
        iDigit = iNO % 10;
        iSum = iSum * iDigit;
        iNO = iNO / 10;
        Mult(iNO);
    }

    return iSum;
}

int main()
{
    int iValue = 0, iRet = 0;

    printf("enter number :\n");
    scanf("%d",&iValue);

    iRet = Mult(iValue);

    printf("%d\n",iRet);

    return EXIT_SUCCESS;
}