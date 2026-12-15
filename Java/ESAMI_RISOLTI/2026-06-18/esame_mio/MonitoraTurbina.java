import java.io.EOFException;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.PipedInputStream;
import java.util.concurrent.atomic.AtomicBoolean;

public class MonitoraTurbina extends Thread
{
    private final AtomicBoolean attivo = new AtomicBoolean(false);
    private PipedInputStream pis = null;

    public MonitoraTurbina(PipedInputStream pis)
    {
        this.pis = pis;
    }

    public void termina()
    {
        attivo.set(false);
    }

    @Override
    public void run() 
    {
        attivo.set(true);
        ObjectInputStream ois = null;

        try {
            ois = new ObjectInputStream(pis);
        } 
        catch (IOException e) {
            e.printStackTrace();
        }

        while(attivo.get())
        {
            try {
                VelocitaAttuale v = (VelocitaAttuale)ois.readObject();
                System.out.println("Velocità attuale: " + v.getVelocitaVento() + " " + v.getTimestamp());
                if(v.getVelocitaVento() > 90)
                {
                    System.out.println("attenzione alta velocita");
                }
            } 
            catch(EOFException ex)
            {
                break;
            }
            catch (Exception e) {
                e.printStackTrace();
                break;
            }
            
        }

        try {
            ois.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
