import java.io.*;
import java.util.Random;

class SimulaPhBuffered implements Runnable 
{
    private final PipedOutputStream pos;
    private volatile boolean running = true;
    private Thread workerThread;

    public SimulaPhBuffered(PipedOutputStream pos) 
    {
        this.pos = pos;
    }

    public void termina() 
    {
        running = false;
        if (workerThread != null) 
        {
            workerThread.interrupt();
        }
    }

    @Override
    public void run() 
    {
        workerThread = Thread.currentThread();
        Random rand = new Random();
        try (BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(pos))) 
        {
            while (running) 
            {
                int ph = rand.nextInt(15);
                bw.write(Integer.toString(ph));
                bw.newLine(); // Necessario per readLine()
                bw.flush();
                Thread.sleep(3000);
            }
        } 
        catch (InterruptedException e) 
        {
            Thread.currentThread().interrupt();
        } 
        catch (IOException e) 
        {
            e.printStackTrace();
        }
    }
}