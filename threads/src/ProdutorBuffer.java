import java.util.concurrent.ThreadLocalRandom;

public class ProdutorBuffer extends Thread {
    private Buffer buffer;

    public ProdutorBuffer(Buffer buffer) {
        this.buffer = buffer;
    }

    // todo: se estorou o limite, a thread deve esperar
    public void run() {
        for (int i = 0; i < 15; i++) {
            int valor = ThreadLocalRandom.current().nextInt(0, 1000 + 1);

            try {
                buffer.put(valor);
                System.out.println("Valor adicionado: " + valor + "\n");
            } catch (ArrayIndexOutOfBoundsException e) {
                System.out.println("Valor " + valor + " não adicionado! Estorou o limite\n");
            }

            try {
                Thread.sleep(1000);
            }
            catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
