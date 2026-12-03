import java.io.*;
import java.nio.ByteBuffer;
import java.util.Random;

public class SimulaPh implements Runnable 
{
    private final PipedOutputStream pos;
    private volatile boolean running = true;
    private Thread workerThread;

    public SimulaPh(PipedOutputStream pos) 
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

        try (pos) { // Chiude automaticamente PipedOutputStream all'uscita
            while (running) 
            {
                int ph = rand.nextInt(15); // 0..14
                
                // Converte l'int (4 byte) in byte[]
                byte[] buffer = ByteBuffer.allocate(4).putInt(ph).array();
                
                pos.write(buffer);
                pos.flush();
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