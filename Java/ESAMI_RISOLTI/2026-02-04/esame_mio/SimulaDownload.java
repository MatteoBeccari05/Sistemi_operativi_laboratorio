import java.util.*;
import java.util.concurrent.atomic.AtomicBoolean;

public class SimulaDownload extends Thread {
    private final AtomicBoolean attivo = new AtomicBoolean(false);
    private Download download;
    private Random r = new Random();

    public SimulaDownload(Download download) {
        this.download = download;
    }

    public void termina() {
        attivo.set(false);
    }

    @Override
    public void run()
    {
        attivo.set(true);
        while(attivo.get())
        {
            //float n = (float)(Math.random()*0.26);
            try
            {
                float n = r.nextFloat(0, 0.26f);
                float tmp = download.getLivello() + n;
                if(tmp > 1)
                {
                    download.setLivello(1);
                }
                else
                {
                    download.setLivello(tmp);
                }
                System.out.println("Valore: " + download.getLivello());
                Thread.sleep(1000);
            }
            catch(InterruptedException e)
            {
                e.printStackTrace();
            }
        }
    }
}
