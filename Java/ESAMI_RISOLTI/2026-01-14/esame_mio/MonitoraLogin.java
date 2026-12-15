import java.io.PipedInputStream;
import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;

public class MonitoraLogin extends Thread 
{
    private PipedInputStream pis = null;
    private final AtomicBoolean attivo = new AtomicBoolean(false);

    public MonitoraLogin(PipedInputStream pis)
    {
        this.pis = pis;
    }

    public void termina()
    {
        attivo.set(false);
    }

    public void run()
    {
        byte buffer[] = new byte[1024];
        int nread = 0;
        attivo.set(true);

        while(attivo.get())
        {
            try {
                while((nread = pis.read(buffer)) > 0)
                {
                    byte message_buffer[] = Arrays.copyOfRange(buffer, 0, nread);
                    String message = new String(message_buffer, Charset.forName("UTF-8"));
                    int valore = Integer.parseInt(message);
                    System.out.println("Numero tentativi: " + valore);

                    if(valore > 20)
                    {
                        System.out.println("attenzione");
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
