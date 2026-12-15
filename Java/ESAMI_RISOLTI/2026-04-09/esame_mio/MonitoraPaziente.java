import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PipedInputStream;
import java.util.concurrent.atomic.AtomicBoolean;

public class MonitoraPaziente implements Runnable
{
    private final AtomicBoolean attivo = new AtomicBoolean(false);
    private BufferedReader br = null;
    private PipedInputStream pis = null;

    public MonitoraPaziente(PipedInputStream pis)
    {
        this.pis = pis;
        br = new BufferedReader(new InputStreamReader(pis));
    }

    public void termina()
    {
        attivo.set(false);
        try {
            br.close();
        } 
        catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void run()
    {
        attivo.set(true);
        String line; 

        while(attivo.get())
        {
            try 
            {
                while((line = br.readLine()) != null)
                {
                    int battito = Integer.parseInt(line);
                    if(battito > 120)
                    {
                        System.out.println("attenzione tachicardia");
                    }
                }
            } 
            catch (IOException e) 
            {
                e.printStackTrace();
            }
            
        }
    }
}
