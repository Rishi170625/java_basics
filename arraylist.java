package java_basics;

import java.util.*;

class arraylist{
    
    public static void main(String args[]){


    
        LinkedList<Integer> list = new LinkedList<>();

        list.add(10);
        list.add(15);
        list.add(1, 15);

        System.out.println("Initial LinkedList " + list);

          // Function call
        list.remove(1);

        System.out.println("After the Index Removal " + list);

        list.remove(Integer.valueOf(15));

        System.out.println("After the Object Removal "
                           + list);
     
        
        ArrayList<String> array = new ArrayList<>();

        
        array.add("Geeks");
        array.add("Geeks");

      	System.out.println("Original List : "+array);
      	
      	
        array.add(1, "For");

      	System.out.println("After Adding element at index 1 : "+ array);
      	
      	
      	array.remove(0);
      
      	System.out.println("Element removed from index 0 : "+ array);
      	
      	
      	
      	array.remove("Geeks");
      
      	System.out.println("Element Geeks removed : "+ array);
      	
      
      	array.set(0, "GFG");
      	
      	
      
        System.out.println("List after updation of value : "+array);
        
        array.set(0,"No");
        System.out.println("List after updation of value : "+array);
        
    }
}

