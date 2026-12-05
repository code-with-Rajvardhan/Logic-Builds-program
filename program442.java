import java.util.*;

class program442
{
    public static void main(String A[] ) 
    { // non synchronised = hashmappu
        HashMap <Integer,String> hobj = new HashMap <Integer,String>();

        hobj.put(11, "amit");
        hobj.put(12, "amit");     // dublicate value
        hobj.put(13, "rohit");
        hobj.put(14, "pooja");
        hobj.put(13, "rohitX");  // dublicate key = 13

        System.out.println(hobj);

        
    }
}

