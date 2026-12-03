import java.io.*;

class MonitoraVascaBuffered implements Runnable 
{
    private final PipedInputStream pis;

    public MonitoraVascaBuffered(PipedInputStream pis) 
    {
        this.pis = pis;
    }

    @Override
    public void run() 
    {
        try (BufferedReader br = new BufferedReader(new InputStreamReader(pis))) 
        {
            String line;
            while ((line = br.readLine()) != null) // null indica EOF (pipe chiusa)
                { 
                int ph = Integer.parseInt(line);
                System.out.println("pH attuale: " + ph);
                if (ph < 6 || ph > 9) 
                {
                    System.out.println("pH fuori soglia: " + ph);
                }
            }
            System.out.println("MonitoraVasca terminato");
        } 
        catch (IOException e) 
        {
            System.out.println("Pipe chiusa: " + e.getMessage());
        }
    }
}