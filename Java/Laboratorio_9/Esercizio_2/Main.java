import java.io.*;

public class Main 
{
    public static void main(String[] args) throws IOException, InterruptedException
    {
        ThreadLoad threadLoad = new ThreadLoad();
        PipedOutputStream pos = new PipedOutputStream();
        PipedInputStream pis = new PipedInputStream(pos);

        Monitor m = new Monitor(threadLoad);
        Sorter s = new Sorter(threadLoad, pos);
        Manager mn = new Manager(pis, m, s);

        Thread tMonitor = new Thread(m);
        Thread tSorter = new Thread(s);
        Thread tManager = new Thread(mn);

        tMonitor.start();
        tSorter.start();
        tManager.start();

        tMonitor.join();
        tSorter.join();
        tManager.join();
    }
}
