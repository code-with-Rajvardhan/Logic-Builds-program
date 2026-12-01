import java.util.Scanner;

class program345
{
    public static int Summation(int Arr[])
    {
        int icnt = 0, iSum = 0;

        for(icnt = 0; icnt < Arr.length; icnt++)
        {
            iSum = iSum + Arr[icnt];
        }

        return  iSum;
    }

    public static float Avg(int Arr[])
    {
        int icnt = 0, iSum = 0;

        for(icnt = 0; icnt < Arr.length; icnt++)
        {
            iSum = iSum + Arr[icnt];
        }

        return  ((float)iSum /  (float)Arr.length);
    }
    public static void main(String A[]) 
    {
       

        int icnt = 0, iSize = 0, iRet = 0;
        float fRet = 0.0f;
        int ptr[] = null;
        
        Scanner scanner = null;
         scanner = new Scanner(System.in);

        System.out.println("enter the no of elements :");
        iSize = scanner.nextInt();

        ptr = new int[iSize];   // step 1: allocate the memory

// step 2 : use the memory

        System.out.println("enter the elements :");
         for(icnt = 0; icnt < ptr.length; icnt++)
        {
            ptr[icnt] = scanner.nextInt();
        }
        
        System.out.println("elements of the array are :");
        for(icnt = 0; icnt < ptr.length; icnt++)
        {
            System.out.println(ptr[icnt]);
        }
        
        iRet = Summation(ptr);
        System.out.println("Summation is :"+iRet);

        fRet = Avg(ptr);
        System.out.println("Avg is :"+fRet);
        
// step 3 : deallocate the memory

        scanner = null;
        ptr = null;

        System.gc();
        
    }
}