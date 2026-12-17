package buffer;

import java.io.IOException;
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
        catch (IOException e)
        {
            e.printStackTrace();
            System.exit(-1);
        }

        SimulaBattito sm = new SimulaBattito(pos);
        MonitoraPaziente mp = new MonitoraPaziente(pis);

        Thread t1 = new Thread(sm);
        Thread t2 = new Thread(mp);

        t1.start();
        t2.start();

        try {
            Thread.sleep(10000);
        } 
        catch (InterruptedException e) {
            e.printStackTrace();
        }

        sm.termina();

        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) 
        {
            e.printStackTrace();
        }
    }
}
