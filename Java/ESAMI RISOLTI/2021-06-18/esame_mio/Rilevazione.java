
import java.io.Serializable;

public class Rilevazione implements Serializable
{
    private int valore;
    long timestamp;

    public Rilevazione(int valore, long timestamp)
    {
        this.valore = valore;
        this.timestamp = timestamp;
    }

    public long getTime() {
        return timestamp;
    }

    public void setTime(long time) {
        this.timestamp = time;
    }

    public int getValore() {
        return valore;
    }

    public void setValore(int valore) {
        this.valore = valore;
    }

}
