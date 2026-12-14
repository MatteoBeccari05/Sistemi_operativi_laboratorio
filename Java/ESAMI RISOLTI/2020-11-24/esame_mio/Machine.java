import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.PipedOutputStream;
import java.util.Random;
import java.util.concurrent.atomic.AtomicBoolean;

public class Machine extends Thread {
    private int num_prodotti;
    private final AtomicBoolean attivo = new AtomicBoolean(false);
    private final PipedOutputStream pos;

    private final Random r;

    public Machine(PipedOutputStream pos) {
        this.pos = pos;
        this.num_prodotti = 0;
        this.r = new Random();
    }

    public void termina() {
        attivo.set(false);
    }

    @Override
    public void run() {
        attivo.set(true);
        ObjectOutputStream oos = null;
        try 
        {
            oos = new ObjectOutputStream(pos);
        } 
        catch (Exception e) {
            e.printStackTrace();
            System.exit(-1);
        }

        while (attivo.get()) 
        {
            num_prodotti++;
            float n = r.nextFloat(-1000, 1000);

            Message msg = new Message(num_prodotti, n);

            try {
                oos.writeObject(msg);
            } catch (IOException e) {
                e.printStackTrace();
            }

            try
            {
                Thread.currentThread().sleep(750);
            }
            catch(InterruptedException e)
            {
                e.printStackTrace();
            }
        }
    }
}
