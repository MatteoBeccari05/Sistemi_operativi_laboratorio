import java.util.*;

public class Monitor implements Runnable
{
    private final ThreadLoad threadLoad;
    private volatile boolean running = true;
    private Thread workerThread;

    public Monitor(ThreadLoad threadLoad)
    {
        this.threadLoad = threadLoad;
    }

    public void termina()
    {
        running = false;
        if(workerThread != null)
        {
            workerThread.interrupt();
        }
    }

    public void run()
    {
        workerThread = Thread.currentThread();
        Random rand = new Random();

        try
        {
            while(running)
            {
                int threadID = rand.nextInt(10);
                double cpu = rand.nextDouble() * 100.0;

                threadLoad.setLoad(threadID, cpu);
                Thread.sleep(200);
            }
        }
        catch (InterruptedException e)
        {
            Thread.currentThread().interrupt();
        }
    }
}