import java.io.Serializable;

public class Message implements Serializable
{
    private int pezziProdotti = 0;
    private float f = 0f;

    public Message(int pezziProdotti, float f)
    {
        this.pezziProdotti = pezziProdotti;
        this.f = f;
    }

    public int getPezziProdotti() {
        return pezziProdotti;
    }

    public float getF() {
        return f;
    }
}
