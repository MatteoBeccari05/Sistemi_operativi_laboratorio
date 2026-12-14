import java.io.Serializable;

public class Download
{
    private float livello; 

    public Download(float livello)
    {
        this.livello = livello;
    }

    public synchronized void setLivello(float livello) 
    {
        this.livello = livello;
    }

    public synchronized float getLivello() 
    {
        return livello;
    }
    
}
