package object;

import java.io.ObjectInputStream;
import java.io.PipedInputStream;
import java.util.concurrent.atomic.AtomicBoolean;

public class MonitoraTurbina extends Thread
{
    private final AtomicBoolean attivo = new AtomicBoolean(false);
    private PipedInputStream pis;

    public MonitoraTurbina(PipedInputStream pis)
    {
        this.pis = pis;
    }

    @Override
    public void run() 
    {
        attivo.set(true);
        ObjectInputStream ois = null;

        try 
        {
            ois = new ObjectInputStream(pis);
        } 
        catch (Exception e) 
        {
            e.printStackTrace();
            return;
        }

        while(attivo.get())
        {
            try 
            {
                VelocitaAttuale v = (VelocitaAttuale) ois.readObject();

                System.out.println("Velocita attuale: " + v.getVelocitaVento() + " " + v.getTimestamp());
                if(v.getVelocitaVento() > 90)
                {
                    System.out.println("Rischio danneggiamento");
                }
            } 
            catch (Exception e) 
            {
                e.printStackTrace();
                break;
            }
        }
    }
}
