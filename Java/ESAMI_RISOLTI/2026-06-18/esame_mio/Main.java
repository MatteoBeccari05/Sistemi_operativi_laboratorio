import java.io.IOException;
import java.io.PipedInputStream;
import java.io.PipedOutputStream;

public class Main 
{
    public static void main(String[] args) 
    {
        PipedInputStream pis = new PipedInputStream();
        PipedOutputStream pos = null;

        try {
            pos = new PipedOutputStream(pis);
        } catch (IOException e) {
            e.printStackTrace();
            System.exit(-1);
        }

        SimulaVento sv = new SimulaVento(pos);;
        MonitoraTurbina mt = new MonitoraTurbina(pis);

        sv.start();
        mt.start();

        try {
            Thread.sleep(30000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        sv.termina();
        mt.termina();

        try {
            sv.join();
            mt.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
