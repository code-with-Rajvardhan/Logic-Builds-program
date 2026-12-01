import java.util.Scanner;

class program342
{
    public static void main(String A[]) 
    {
       // int Arr[5] = {0}; wrong

        int Arr[] = new int[5];   // bcz its dynamically 
        int icnt = 0;

        Scanner scanner = new Scanner(System.in);

        System.out.println("enter the elements :");

         for(icnt = 0; icnt < Arr.length; icnt++)
        {
            Arr[icnt] = scanner.nextInt();
        }
        
        System.out.println("elements of the array are :");

        for(icnt = 0; icnt < Arr.length; icnt++)
        {
            System.out.println(Arr[icnt]);
        }
        
    }
}