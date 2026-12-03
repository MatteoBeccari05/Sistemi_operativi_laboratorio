import java.io.*;
import java.nio.ByteBuffer;

public class MonitoraVasca implements Runnable 
{
    private final PipedInputStream pis;

    public MonitoraVasca(PipedInputStream pis) 
    {
        this.pis = pis;
    }

    @Override
    public void run() 
    {
        byte[] buffer = new byte[4]; // Un int occupa 4 byte

        try (pis) {
            while (true) 
            {
                // Legge fino a 4 byte; restituisce -1 quando la pipe viene chiusa (EOF)
                int bytesLetti = pis.read(buffer);
                if (bytesLetti == -1) 
                {
                    System.out.println("MonitoraVasca terminato");
                    break;
                }

                // Ricostruisce l'int dai 4 byte letti
                int ph = ByteBuffer.wrap(buffer).getInt();
                
                System.out.println("Ph attuale: " + ph);
                if (ph < 6 || ph > 9) 
                {
                    System.out.println("Ph fuori soglia: " + ph);
                }
            }
        } 
        catch (IOException e) 
        {
            System.out.println("Pipe chiusa: " + e.getMessage());
        }
    }
}