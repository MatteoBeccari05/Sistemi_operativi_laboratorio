package struttura_dati;
import java.util.Scanner;

public class Main 
{
    public static void main(String[] args) 
    {
        Download download = new Download();
        Scanner s = new Scanner(System.in);
        System.out.print("Inserire valore: ");
        download.setLivello(s.nextFloat());

        SimulaDownload sd = new SimulaDownload(download);
        AnalizzaDownload ad = new AnalizzaDownload(download);

        sd.start();
        ad.start();

        try 
        {
            Thread.sleep(10000);
        } 
        catch (InterruptedException e) {
            e.printStackTrace();
        }

        sd.termina();
        ad.termina();

        try 
        {
            sd.join();
            ad.join();
        } 
        catch (InterruptedException e) 
        {
            e.printStackTrace();
        }
    }
}
