public class Main {
    public static void main(String[] args) {
        Consumi consumo = new Consumi();
        SimulaConsumi sc = new SimulaConsumi(consumo);

        Thread t1 = new Thread(sc);
        t1.start();

        float precedente = 0.0f, attuale = 0.0f;
        int count = 0;

        while (true) {
            try {
                Thread.sleep(900);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            attuale = consumo.getConsumi();
            System.out.println("Consumo rilevato: " + attuale);

            if (attuale > precedente) {
                if ((attuale - precedente) > (precedente * 30) / 100) {
                    System.out.println("superato il 30%");
                }
            }

            if (attuale > 20) {
                count++;
            } else {
                count = 0;
            }

            if (count == 3) {
                sc.termina();
                break;

            }
        }

        try {
            t1.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
