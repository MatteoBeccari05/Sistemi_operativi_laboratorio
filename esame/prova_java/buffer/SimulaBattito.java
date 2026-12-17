package buffer;

import java.io.BufferedWriter;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.PipedOutputStream;
import java.util.Random;
import java.util.concurrent.atomic.AtomicBoolean;

public class SimulaBattito implements Runnable
{
    private final AtomicBoolean attivo = new AtomicBoolean(false);
    private Random r;
    private PipedOutputStream pos;
    private BufferedWriter bw = null;

    public SimulaBattito(PipedOutputStream pos)
    {
        this.pos = pos;
        this.r = new Random();
        this.bw = new BufferedWriter(new OutputStreamWriter(this.pos));
    }

    public void termina()
    {
        attivo.set(false);
        try
        {
            bw.close();
        }
        catch (IOException e)
        {
            e.printStackTrace();
        }
    }

    @Override
    public void run() 
    {
        attivo.set(true);

        while(attivo.get())
        {
            try
            {
                int battito = r.nextInt(39, 201);
                bw.write(Integer.toString(battito));
                bw.newLine();
                bw.flush();

                Thread.sleep(2000);
            } 
            catch (InterruptedException e) 
            {
                e.printStackTrace();
            }
            catch(IOException ex)
            {
                ex.printStackTrace();
                break;
            }
        }
    }
}
