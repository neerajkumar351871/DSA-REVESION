 import java.util.*;
public class hashmap
{
    public static void main(String args[])
    {
        // Create.
      HashMap<String,Integer>hm= new HashMap<>(); 
        // Insert 0(1).
      hm.put("India",150);
      hm.put("Bhutan",120);
      hm.put("BanglaDesh",120);
      System.out.println(hm);
       
        // Get o(1);
       System.out.print(hm.get("Bhutan"));// Take key and return values.
        
        //Contains.o(1).
      System.out.println(hm.containsKey("india"));
        
      //remove() o(1).
        System.out.println(hm.remove("Bhutan"));

        // Print.
        System.out.print(hm);
        
    }
}