import java.io.*;

class MisuraPh implements Serializable 
{
    private final int ph;

    public MisuraPh(int ph) 
    {
        this.ph = ph;
    }

    public int getPh() 
    {
        return ph;
    }
}