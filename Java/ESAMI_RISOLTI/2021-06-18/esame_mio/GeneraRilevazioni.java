
import java.io.IOException;
import java.io.ObjectOutput;
import java.io.ObjectOutputStream;
import java.io.PipedOutputStream;
import java.util.Random;
import java.util.concurrent.atomic.AtomicBoolean;

public class GeneraRilevazioni extends Thread
{
    private final AtomicBoolean attivo = new AtomicBoolean(false);
    private PipedOutputStream pos;
    private Random r;

    public GeneraRilevazioni(PipedOutputStream pos)
    {
        this.pos = pos;
        r = new Random();
    }

    public void termina()
    {
        attivo.set(false);
        this.interrupt();
    }

    public void run()
    {
        attivo.set(true);
        ObjectOutput oos = null;
        try 
        {
            oos = new ObjectOutputStream(pos);
        } 
        catch (IOException e) 
        {
            e.printStackTrace();
        }

        while(attivo.get())
        {
            try 
            {
                int valore = r.nextInt(0, 200);
                Rilevazione r = new Rilevazione(valore, System.currentTimeMillis());
                oos.writeObject(r);
                oos.flush();
            }
            catch(IOException ex)
            {
                ex.printStackTrace();
                System.exit(-1);
            }


            try
            {
                Thread.sleep(3000);
            }
            catch (InterruptedException e) 
            {
                Thread.currentThread().interrupt();
            }
        }
    }
}

