public class Consumi 
{
    private float consumi;

    public synchronized void setConsumi(float consumi) {
        this.consumi = consumi;
    }

    public synchronized float getConsumi() {
        return consumi;
    }

}
