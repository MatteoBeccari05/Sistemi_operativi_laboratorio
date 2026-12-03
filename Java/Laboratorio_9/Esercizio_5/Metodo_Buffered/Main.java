import java.io.*;

public class Main 
{
    public static void main(String[] args) throws IOException, InterruptedException 
    {
        PipedOutputStream pos = new PipedOutputStream();
        PipedInputStream pis = new PipedInputStream(pos);

        SimulaPhBuffered simula = new SimulaPhBuffered(pos);
        MonitoraVascaBuffered monitora = new MonitoraVascaBuffered(pis);

        Thread tSimula = new Thread(simula);
        Thread tMonitora = new Thread(monitora);

        tSimula.start();
        tMonitora.start();

        Thread.sleep(10000);

        simula.termina();

        tSimula.join();
        tMonitora.join();
    }
}