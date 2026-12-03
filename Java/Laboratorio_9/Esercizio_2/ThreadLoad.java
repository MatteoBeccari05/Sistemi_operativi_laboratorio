import java.util.HashMap;
import java.util.Map;

public class ThreadLoad 
{
    private final Map<Integer, Double> loads = new HashMap<>();

    public synchronized void setLoad(int threadId, double cpuLoad) 
    {
        loads.put(threadId, cpuLoad);
    }

    // Restituisce una coppia [threadId, maxCpuLoad], oppure null se la mappa è vuota
    public synchronized Map.Entry<Integer, Double> getMaxLoad() 
    {
        Map.Entry<Integer, Double> maxEntry = null;
        for (Map.Entry<Integer, Double> entry : loads.entrySet()) 
        {
            if (maxEntry == null || entry.getValue() > maxEntry.getValue()) 
            {
                maxEntry = Map.entry(entry.getKey(), entry.getValue());
            }
        }
        return maxEntry;
    }
}