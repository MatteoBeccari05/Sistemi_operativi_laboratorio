package struttura_dati;
import java.util.concurrent.atomic.AtomicBoolean;

public class AnalizzaDownload extends Thread
{
    private Download download;
    private final AtomicBoolean attivo = new AtomicBoolean(false);

    public AnalizzaDownload(Download download)
    {
        this.download = download;
    }

    public void termina()
    {
        attivo.set(false);
    }

    @Override
    public void run() 
    {
        attivo.set(true);
        while(attivo.get())
        {
            try {
                float livello = download.getLivello();
                System.out.println("Avanzamento: " + livello);
                if(livello > 0.8)
                {
                    System.out.println("Download quasi terminato");
                }
                Thread.sleep(2000);
            } 
            catch (InterruptedException e) 
            {
                e.printStackTrace();
            }
        }
    }
}
