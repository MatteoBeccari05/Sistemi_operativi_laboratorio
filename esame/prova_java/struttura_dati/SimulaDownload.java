package struttura_dati;
import java.util.concurrent.atomic.AtomicBoolean;

public class SimulaDownload extends Thread
{
    private final AtomicBoolean attivo = new AtomicBoolean(false);
    private Download download;

    public SimulaDownload(Download download)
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
            try 
            {
                float inc = (float)(Math.random() * 0.25);
                float corrente = download.getLivello();
                float nuovo = inc + corrente;
                if(corrente > 1)
                {
                    nuovo = 1f;
                }
                download.setLivello(nuovo);
                Thread.sleep(1000);
            } 
            catch (InterruptedException e) 
            {
                e.printStackTrace();
            }
        }
    }
}
