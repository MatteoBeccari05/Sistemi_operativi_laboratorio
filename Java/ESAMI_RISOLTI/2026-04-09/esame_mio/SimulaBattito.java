import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.PipedOutputStream;
import java.util.Random;
import java.util.concurrent.atomic.AtomicBoolean;

public class SimulaBattito implements Runnable
{
    private final AtomicBoolean attivo = new AtomicBoolean(false);
    private PipedOutputStream pos = null;
    private BufferedWriter bw = null;
    private Random r;

    public SimulaBattito(PipedOutputStream pos)
    {
        this.pos = pos;
        bw = new BufferedWriter(new OutputStreamWriter(pos));
        r = new Random();
    }

    public void termina()
    {
        attivo.set(false);
        try {
            bw.close();
        } 
        catch (IOException e) {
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
                Thread.sleep(2000);
                int battito = r.nextInt(39, 201);
                bw.write(Integer.toString(battito));
                bw.newLine();
                bw.flush();

                System.out.println("Valore rilevato: " + battito);
            } 
            catch (InterruptedException e) 
            {
                e.printStackTrace();
            }
            catch (IOException ex)
            {
                ex.printStackTrace();
                break;
            }
        }
    }
}