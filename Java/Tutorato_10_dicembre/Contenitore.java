public class Contenitore
{
    private int livello;

    public Contenitore()
    {
        this.livello = 0;
    }

    public synchronized void setLivello(int livello)
    {
        if(livello < 0 || livello > 100)
        {
            throw new IllegalArgumentException("Il livello deve essere compreso tra 0 e 100");
        }
        this.livello = livello;
    }

    public synchronized int getLivello()
    {
        return this.livello;
    }
}