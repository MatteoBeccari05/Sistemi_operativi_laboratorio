package buffer;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PipedInputStream;
import java.util.concurrent.atomic.AtomicBoolean;

public class MonitoraPaziente implements Runnable
{
    private final AtomicBoolean attivo = new AtomicBoolean(false);
    private PipedInputStream pis; 
    BufferedReader br = null;

    public MonitoraPaziente(PipedInputStream pis)
    {
        this.pis = pis;
        this.br = new BufferedReader(new InputStreamReader(this.pis));
    }

    @Override
    public void run() 
    {
        attivo.set(true);
        try
        {
            String line;
            while(attivo.get() && (line = br.readLine()) != null)
            {
                int battito = Integer.parseInt(line);
                System.out.println("Battito: " + battito);
                if(battito > 120)
                {
                    System.out.println("Tachicardia");
                }
            }
        }
        catch (IOException e)
        {
            e.printStackTrace();
        }
    }
}
