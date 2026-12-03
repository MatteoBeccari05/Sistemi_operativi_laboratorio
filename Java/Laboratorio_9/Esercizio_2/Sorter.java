import java.io.*;
import java.util.Map;

public class Sorter implements Runnable 
{
    private final ThreadLoad threadLoad;
    private final PipedOutputStream pos;
    private volatile boolean running = true;
    private Thread workerThread;

    public Sorter(ThreadLoad threadLoad, PipedOutputStream pos)
    {
        this.threadLoad = threadLoad;
        this.pos = pos;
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

        try (DataOutputStream dos = new DataOutputStream(pos))
        {
            while(running)
            {
                Map.Entry<Integer, Double> maxEntry = threadLoad.getMaxLoad();
                if(maxEntry != null)
                {
                    dos.writeInt(maxEntry.getKey());
                    dos.writeDouble(maxEntry.getValue());
                    dos.flush();
                }
                Thread.sleep(150);
            }
        }
        catch (InterruptedException e)
        {
            Thread.currentThread().interrupt();
        }
        catch (IOException e)
        {
            // Ignora eccezione se Manager chiude la pipe dopo i 10 messaggi
        }
    }
}
