import  java.util.Scanner;

class Number
{
    private int Arr[];

    public Number(int iSize)
    {
        Arr = new int [iSize];

    }

    public  void Accept()
    {
        Scanner scanner = new Scanner(System.in);
        int icnt = 0;

        System.out.println("enter the elements :");

        for(icnt = 0; icnt < Arr.length; icnt++)
        {
            Arr[icnt] = scanner.nextInt();
        }
    }

    public  void  Display()
    {
        int icnt = 0;

        System.out.println("elements the array are :");

         for(icnt = 0; icnt < Arr.length; icnt++)
        {
            System.out.println(Arr[icnt]);
        }
    }

    public int  Summation()
    {
        int icnt = 0, iSum = 0;

         for(icnt = 0; icnt < Arr.length; icnt++)
        {
           iSum = iSum + Arr[icnt];
        }
        return  iSum;
    }

    public float  Avg()
    {
        int icnt = 0, iSum = 0;

         for(icnt = 0; icnt < Arr.length; icnt++)
        {
           iSum = iSum + Arr[icnt];
        }
        return  (float)iSum / (float) Arr.length;
    }

}

class program357
{
    public static void main(String A[]) 
    {
        int iRet = 0;
        float fRet = 0.0f;

        Number nobj1 = new Number(5);

        nobj1.Accept();
        nobj1.Display();

        iRet = nobj1.Summation();
        System.out.println("Summation is :"+iRet);
        
        fRet = nobj1.Avg();
        System.out.println("Avg is :"+fRet);

        nobj1 = null;
        System.gc();
    }
}