import java.util.*;

class program430
{
    public static void main(String A[] ) 
    { 
        
       Stack <String> sobj = new Stack <String>();

       System.out.println(sobj.empty()); // true
       
       sobj.push("pune");
       sobj.push("mumbai");
       sobj.push("satara");
       sobj.push("nashik");
       
       System.out.println(sobj.empty());  // false

       System.out.println(sobj);
       
       System.out.println(sobj.search("satara"));  // 2 this is index no of satara
       System.out.println(sobj.search("sangli"));  //-1

       sobj.clear();
       

    }
}