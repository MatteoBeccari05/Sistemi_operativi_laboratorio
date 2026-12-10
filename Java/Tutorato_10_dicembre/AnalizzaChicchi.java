public class AnalizzaChicchi extends Thread
{
    private final Contenitore contenitore;
    private volatile boolean attivo = true;

    public AnalizzaChicchi(Contenitore contenitore)
    {
        this.contenitore = contenitore;
    }

    public void termina()
    {
        this.attivo = false;
        this.interrupt();
    }

    public void run()
    {
        while(attivo)
        {
            try
            {
                Thread.sleep(3000);
                int livelloAttuale = contenitore.getLivello();
                if(livelloAttuale < 20)
                {
                    System.out.println("Livello basso");
                }
                else
                {
                    System.out.println("Livello OK");
                }
            }
            catch(InterruptedException e)
            {
                if(!attivo)
                {
                    break;
                }
            }
        }
    }
}
