import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.PipedOutputStream;
import java.util.Random;
import java.util.concurrent.atomic.AtomicBoolean;

public class SimulaVento extends Thread
{
    private final AtomicBoolean attivo = new AtomicBoolean(false);
    private PipedOutputStream pos = null;
    private Random r;

    public SimulaVento(PipedOutputStream pos)
    {
        this.pos = pos;
        r = new Random();
    }

    public void termina()
    {
        attivo.set(false);
    }

    public void run()
    {
        attivo.set(true);
        ObjectOutputStream oos = null;
        try 
        {
            oos = new ObjectOutputStream(pos);
        } 
        catch (Exception e) {
            e.printStackTrace();
        }

        while(attivo.get())
        {
            int velocitaVento = r.nextInt(0 ,120);
            VelocitaAttuale v = new VelocitaAttuale(velocitaVento, System.currentTimeMillis());
            try {
                oos.writeObject(v);
                oos.flush();
                Thread.sleep(4000);
            } 
            catch (InterruptedException ex)
            {
                Thread.currentThread().interrupt();
            }
            catch (IOException e) 
            {
                e.printStackTrace();
                break;
            }
        }

        try
        {
            oos.close();
        }
        catch (IOException e)
        {
            e.printStackTrace();
            
        }
    }
}
