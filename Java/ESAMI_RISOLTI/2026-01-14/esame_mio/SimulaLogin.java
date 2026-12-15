import java.io.IOException;
import java.io.PipedOutputStream;
import java.nio.charset.Charset;
import java.util.Random;
import java.util.concurrent.atomic.AtomicBoolean;

public class SimulaLogin extends Thread  
{
    private final AtomicBoolean attivo = new AtomicBoolean(false);
    private Random r;
    private PipedOutputStream pos = null;

    public SimulaLogin(PipedOutputStream pos)
    {
        this.pos = pos;
        r = new Random();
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
            int valore = r.nextInt(0, 51);
            String msg = "" + valore;
            byte[] data = msg.getBytes(Charset.forName("UTF-8"));

            try
            {
                pos.write(data, 0, data.length);
                pos.flush();
            }
            catch (IOException e)
            {
                e.printStackTrace();
            }

            try
            {
                Thread.sleep(10000);
            }
            catch(InterruptedException e)
            {
                e.printStackTrace();
            }
        }

        try
        {
            pos.close();
        }
        catch(IOException e)
        {
            e.printStackTrace();
        }
    }
}
    


