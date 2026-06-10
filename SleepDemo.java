package java_basics;

class SleepDemo extends Thread
{
    public void run()
    {
        for(int i=1; i<=5; i++)
        {
            try
            {
                Thread.sleep(3000);
            }
            catch(Exception e)
            {
            }

            System.out.println(i);
        }
    }

    public static void main(String[] args)
    {
        SleepDemo t = new SleepDemo();

        t.start();
    }
} 