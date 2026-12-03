import java.io.*;

public class Manager implements Runnable
{
    private final PipedInputStream pis;
    private final Monitor monitor;
    private final Sorter sorter;

    public Manager(PipedInputStream pis, Monitor monitor, Sorter sorter)
    {
        this.pis = pis;
        this.monitor = monitor;
        this.sorter = sorter;
    }

    public void run()
    {
        try (DataInputStream dis = new DataInputStream(pis))
        {
            for(int i = 0; i < 10; i++)
            {
                int id = dis.readInt();
                double cpu = dis.readDouble();
                System.out.printf("[%d/10] Thread con carico massimo -> ID: %d, CPU Load: %.2f\n", i+1, id, cpu);
            }
        }
        catch (IOException e)
        {
            e.printStackTrace();
        }
        finally
        {
            monitor.termina();
            sorter.termina();
        }
    }
}
