package struttura_dati;
public class Download
{
    private float livello;

    public synchronized void setLivello(float livello) {
        this.livello = livello;
    }

    public synchronized float getLivello() {
        return livello;
    }
}
