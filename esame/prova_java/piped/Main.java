package piped;

import java.io.PipedInputStream;
import java.io.PipedOutputStream;

public class Main 
{
    public static void main(String[] args) 
    {
        PipedInputStream pis = new PipedInputStream();
        PipedOutputStream pos = null;

        try 
        {
            pos = new PipedOutputStream(pis);
        } 
        catch (Exception e) 
        {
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
        } 
        catch (InterruptedException e) 
        {
            e.printStackTrace();
        }

        sl.termina();

        try 
        {
            sl.join();
            ml.join();
        } 
        catch (InterruptedException e) 
        {
            e.printStackTrace();
        }
    }
}
