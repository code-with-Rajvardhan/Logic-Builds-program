import java.util.*;

class program413
{
    public static void main(String A[]) 
    {
        ArrayList <Integer> aobj = new ArrayList <Integer>(10);

        aobj.add(11);
        aobj.add(21);
        aobj.add(51);
        aobj.add(101);
        aobj.add(111);

       
        int isum = 0;

        for(int icnt = 0; icnt < aobj.size(); icnt++)  // variable is created inside the loop
        {
            isum = isum + aobj.get(icnt);
        }
        
        System.out.println(isum);

        aobj.clear();
        System.out.println(aobj);
    }
}