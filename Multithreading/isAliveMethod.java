import java.util.*;

public class isAliveMethod
{
 public static void main(String ss[])
 {
  Thread t1 = new Thread(()->{
  
  try{
    Thread.sleep(2000);
  
  }
  catch(Exception e)
  {
     System.out.println(e);
  }
  
  });
  
  
  System.out.println(t1.isAlive());
  
  t1.start();
  
  System.out.println(t1.isAlive());
  
  
  
  
  
 
 
 
 
 }
}