import java.util.Scanner;
public class Main 
{
    public static void main(String[] args) 
    {
        Scanner scanner = new Scanner(System.in);
        float n = scanner.nextFloat();

        Download d = new Download(n);
        SimulaDownload sd = new SimulaDownload(d);
        AnanlizzaDownload ad = new AnanlizzaDownload(d);

        sd.start();
        ad.start();

        try {
            Thread.sleep(10000);
            sd.termina();
            ad.termina();

            sd.join();
            ad.join();
        } 
        catch (InterruptedException e) 
        {
            e.printStackTrace();
        } 
    }
}
