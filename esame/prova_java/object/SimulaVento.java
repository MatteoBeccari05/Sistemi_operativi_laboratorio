package object;

import java.io.ObjectOutputStream;
import java.io.PipedOutputStream;
import java.util.Random;
import java.util.concurrent.atomic.AtomicBoolean;

public class SimulaVento extends Thread
{
    private final AtomicBoolean attivo = new AtomicBoolean(false);
    private PipedOutputStream pos;
    private Random r;
    
    public SimulaVento(PipedOutputStream pos)
    {
        this.pos = pos;
        r = new Random();
    }

    public void termina()
    {
        attivo.set(false);
        Thread.currentThread().interrupt();
    }
     
    @Override
    public void run() 
    {
        attivo.set(true);
        ObjectOutputStream oos = null;
        try 
        {
            oos = new ObjectOutputStream(pos);
        } 
        catch (Exception e) 
        {
            e.printStackTrace();
        }

        while (attivo.get()) 
        {
            try 
            {
                int vento = r.nextInt(0, 121);
                VelocitaAttuale v = new VelocitaAttuale(vento, System.currentTimeMillis());
                oos.writeObject(v);
                oos.flush();
                Thread.sleep(4000);
            } 
            catch (Exception e) 
            {
                e.printStackTrace();
            }
        }
    }
}
