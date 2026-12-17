package piped;

import java.io.IOException;
import java.io.PipedOutputStream;
import java.nio.charset.Charset;
import java.util.Random;
import java.util.concurrent.atomic.AtomicBoolean;

public class SimulaLogin extends Thread
{
    private final AtomicBoolean attivo = new AtomicBoolean(false);
    private PipedOutputStream pos;
    private Random r;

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
        while (attivo.get()) 
        {
            try 
            {
                int numeroTentativi = r.nextInt(0, 50);
                String str = "" + numeroTentativi;
                byte msg[] = str.getBytes(Charset.forName("UTF-8"));
                pos.write(msg, 0, msg.length);
                pos.flush();
                System.out.println("Valore: " + numeroTentativi);

                Thread.sleep(10000);
            } 
            catch (Exception e) 
            {
                e.printStackTrace();
            }
        }

        try 
        {
            pos.close();
        } 
        catch (IOException e) 
        {
            e.printStackTrace();
        }
    }
}
