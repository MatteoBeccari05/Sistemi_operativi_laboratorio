import java.util.concurrent.atomic.AtomicBoolean;

public class AnanlizzaDownload extends Thread
{
    private final AtomicBoolean attivo = new AtomicBoolean(false);
    private Download download;

    public AnanlizzaDownload(Download download)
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
            if(download.getLivello() > 0.8)
            {
                System.out.println("Download quasi completato");
            }

            try
            {
                Thread.sleep(2000);
            }
            catch(InterruptedException e)
            {
                e.printStackTrace();
            }
        }
    }
}
