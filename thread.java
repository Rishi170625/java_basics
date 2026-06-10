package java_basics;
import java.io.*;
import java.util.*;

class MyThread extends Thread{
    public void run(){
        int i;
      	for(i=1;i<=5;i++) {
      		System.out.println(i + ". My Name is Rishi");
      		
      	}
      	}
}

public class thread{
    
  	public static void main(String args[]){
  	    
      	MyThread t1 = new MyThread();
      	t1.start();
      	for(int i=1;i<=5;i++) {
      		System.out.println(i+". My Father Name is Vijayakumar");
      	}
      	
    }
}
