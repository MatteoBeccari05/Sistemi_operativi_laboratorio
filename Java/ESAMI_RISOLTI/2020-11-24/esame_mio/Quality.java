
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.PipedInputStream;
import java.util.concurrent.atomic.AtomicBoolean;

public class Quality extends Thread
{
    private PipedInputStream pis = new PipedInputStream();
    private final AtomicBoolean attivo = new AtomicBoolean(false);

    public Quality(PipedInputStream pis)
    {
        this.pis = pis;
    }

    public void termina()
    {
        attivo.set(false);
    }

    public void run()
    {
        attivo.set(true);
        ObjectInputStream ois = null;

        try
        {
            ois = new ObjectInputStream(pis);
        }
        catch(IOException e)
        {
            e.printStackTrace();
        }

        while(attivo.get())
        {
            try 
            {
                Message msg = (Message)ois.readObject();
                float f = msg.getF();

                if(f > 0)
                {
                    System.out.println("OK");
                }
                else
                {
                    System.out.println("Errore: " + msg.getPezziProdotti());
                }
            } 
            catch (Exception e) {
            }
        }
    }
}
