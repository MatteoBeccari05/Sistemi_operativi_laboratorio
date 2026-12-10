import java.util.*;

public class Main 
{
    public static void main(String[] args) 
    {
        Contenitore contenitore = new Contenitore();
        Scanner scanner = new Scanner(System.in);

        int livelloIniziale = -1;
        while(livelloIniziale < 0 || livelloIniziale > 100)
        {
            System.out.print("Inserire chicchi: ");
            if(scanner.hasNextInt())
            {
                livelloIniziale = scanner.nextInt();
                if(livelloIniziale < 0 || livelloIniziale > 100)
                {
                    System.err.println("Valore non valido");
                }
            }
            else
            {
                System.out.println("Input non valido");
                scanner.next();
            }
        }

        scanner.close();

        contenitore.setLivello(livelloIniziale);
        System.out.println("Livello iniziale: " + contenitore.getLivello());

        SimulaContenitore sc = new SimulaContenitore(contenitore);
        AnalizzaChicchi ac = new AnalizzaChicchi(contenitore);

        sc.start();
        ac.start();

        try
        {
            Thread.sleep(30000);
            System.out.println("Trascorsi 30 secondi");
            sc.termina();
            ac.termina();

            sc.join();
            ac.join();
        }
        catch (InterruptedException e)
        {
            System.out.println("Terminato");
            Thread.currentThread().interrupt();
        }
    }
}
