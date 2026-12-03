import java.io.*;
import java.util.Random;

class SimulaPhObject implements Runnable 
{
    private final PipedOutputStream pos;
    private volatile boolean running = true;
    private Thread workerThread;

    public SimulaPhObject(PipedOutputStream pos) 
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
        try (ObjectOutputStream oos = new ObjectOutputStream(pos)) 
        {
            oos.flush(); // Invia subito l'header per sbloccare ObjectInputStream
            while (running) 
            {
                int ph = rand.nextInt(15);
                oos.writeObject(new MisuraPh(ph));
                oos.flush();
                oos.reset(); // Evita memory leak nella cache degli oggetti serializzati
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