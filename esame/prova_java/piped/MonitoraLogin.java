package piped;

import java.io.PipedInputStream;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;

public class MonitoraLogin extends Thread 
{
    private final AtomicBoolean attivo = new AtomicBoolean(false);
    private PipedInputStream pis;

    public MonitoraLogin(PipedInputStream pis) 
    {
        this.pis = pis;
    }

    @Override
    public void run() 
    {
        attivo.set(true);
        byte buffer[] = new byte[1024];
        int nread = 0;
        try 
        {
            while ((nread = pis.read(buffer)) > 0) 
            {
                byte msg[] = Arrays.copyOfRange(buffer, 0, nread);
                String str = new String(msg, Charset.forName("UTF-8"));
                int n = Integer.parseInt(str);

                System.out.println("Tentativi arrivati: " + n);
                if (n > 20) 
                {
                    System.out.println("Possibile attacco informatico");
                }
            }
        } 
        catch (Exception e) 
        {
            e.printStackTrace();
        }
    }
}
