import java.util.Random;
import java.util.concurrent.atomic.AtomicBoolean;

public class SimulaConsumi implements Runnable
{
    private Random r;
    private Consumi consumi = null;
    private final AtomicBoolean attivo = new AtomicBoolean(false);

    public SimulaConsumi(Consumi consumo)
    {
        r = new Random();
        this.consumi = consumo;
    }

    public void termina()
    {
        attivo.set(false);
    }

    public void run()
    {
        attivo.set(true);

        while(attivo.get())
        {
            float consumo = r.nextFloat(0, 31);
            consumi.setConsumi(consumo);
            System.out.println("consumo: "+ consumo);

            try
            {
                Thread.sleep(1000);
            }
            catch (InterruptedException e)
            {
                e.printStackTrace();
            }
        }
    }
}
