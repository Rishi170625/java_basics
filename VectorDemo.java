package java_basics;
import java.util.*;
import java.io.*;


class VectorDemo {
	
	  
	    public static void main(String[] args)
	    {
	        
	        Vector v = new Vector();

	        
	        v.add(1);
	        v.add(2);
	        v.add("Geeks");
	        v.add("forGeeks");
	        v.add(4);

	        
	        v.remove(1);
	        v.remove(Integer.valueOf(1));

	        System.out.println("After removal: " + v);
	    }
	}


