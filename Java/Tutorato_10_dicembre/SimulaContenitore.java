import java.util.*;

public class SimulaContenitore extends Thread
{
    private final Contenitore contenitore;
    private final Random r;
    private volatile boolean attivo = true;

    public SimulaContenitore(Contenitore contenitore)
    {
        this.contenitore = contenitore;
        this.r = new Random();
    }

    public void termina()
    {
        this.attivo = false;
        this.interrupt();
    }

    public void run()
    {
        while(attivo)
        {
            try
            {
                Thread.sleep(1000);
                int newLivello = r.nextInt(101);
                contenitore.setLivello(newLivello);
            }
            catch(InterruptedException e)
            {
                if(!attivo)
                {
                    break;
                }
            }
        }
    }
}
