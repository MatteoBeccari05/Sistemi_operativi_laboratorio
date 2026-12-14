import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.PipedInputStream;
import java.io.PipedOutputStream;
import java.util.Scanner;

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

        int valore = 0;
        while (true) 
        { 
            Scanner s = new Scanner(System.in);
            valore = s.nextInt();
            if(valore >= 100 && valore <= 200)
            {
                break;
            }
            else
            {
                System.out.println("valore errato");
            }
        }

        GeneraRilevazioni gr = new GeneraRilevazioni(pos);
        gr.start();

        ObjectInputStream ois = null;
        try 
        {
            ois = new ObjectInputStream(pis);
        } 
        catch (IOException e) 
        {
            e.printStackTrace();
            System.exit(-1);
        }

        int count = 0;
        int countCons = 0;
        Rilevazione r = null;

        while(count < 10)
        {
            try
            {
                r = (Rilevazione) ois.readObject();
            }
            catch(IOException e)
            {
                e.printStackTrace();
            }
            catch(ClassNotFoundException ex)
            {
                ex.printStackTrace();
            }
            
            if(r.getValore() <= 50)
            {
                System.out.println("basso: " + r.getValore());
            }
            else if(r.getValore() <= 100)
            {
                System.out.println("moderato: " + r.getValore());
            }
            else
            {
                System.out.println("alto: " + r.getValore());
            }

            if(r.getValore() > valore)
            {
                countCons++;
            }
            else
            {
                countCons = 0;
            }
            if(countCons >= 3)
            {
                System.out.println("attenzione");
            }
            count++;
        }

        gr.termina();

        try
        {
            gr.join();
        }
        catch(InterruptedException e)
        {
            e.printStackTrace();
        }
    }
}