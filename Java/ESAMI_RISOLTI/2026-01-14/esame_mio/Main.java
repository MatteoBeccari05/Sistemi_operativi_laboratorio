import java.io.IOException;
import java.io.PipedInputStream;
import java.io.PipedOutputStream;

public class Main
{
    public static void main(String[] args) 
    {
        PipedOutputStream pos = null;
        PipedInputStream pis = new PipedInputStream();

        try {
            pos = new PipedOutputStream(pis);
        } 
        catch (IOException e) {
            e.printStackTrace();
            System.exit(-1);
        }

        SimulaLogin sl = new SimulaLogin(pos);
        MonitoraLogin ml = new MonitoraLogin(pis);

        sl.start();
        ml.start();

        try
        {
            Thread.sleep(20000);
            sl.termina();
            ml.termina();

            sl.join();
            ml.join();
        }
        catch(InterruptedException e)
        {
            e.printStackTrace();
        }
    }
}