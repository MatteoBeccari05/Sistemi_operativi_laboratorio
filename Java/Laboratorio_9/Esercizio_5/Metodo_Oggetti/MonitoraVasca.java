import java.io.*;

class MonitoraVascaObject implements Runnable 
{
    private final PipedInputStream pis;

    public MonitoraVascaObject(PipedInputStream pis) 
    {
        this.pis = pis;
    }

    @Override
    public void run() 
    {
        try (ObjectInputStream ois = new ObjectInputStream(pis)) 
        {
            while (true) 
            {
                MisuraPh misura = (MisuraPh) ois.readObject();
                int ph = misura.getPh();
                System.out.println("pH attuale: " + ph);
                if (ph < 6 || ph > 9) 
                {
                    System.out.println("pH fuori soglia: " + ph);
                }
            }
        } 
        catch (EOFException e) 
        {
            System.out.println("MonitoraVasca terminato");
        } 
        catch (IOException | ClassNotFoundException e) 
        {
            System.out.println("Chiusura: " + e.getMessage());
        }
    }
}