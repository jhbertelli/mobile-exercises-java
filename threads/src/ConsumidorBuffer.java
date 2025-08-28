public class ConsumidorBuffer extends Thread {
    private Buffer buffer;

    public ConsumidorBuffer(Buffer buffer) {
        this.buffer = buffer;
    }

    // todo: se não há número, a thread deve esperar
    public void run() {
        for (int i = 0; i < 10; i++) {
            try {
                int valor = buffer.get();
                System.out.println("Valor pego: " + valor + "\n");
            } catch (IndexOutOfBoundsException e) {
                System.out.println("Nenhum valor foi pego!");
            }
            try {
                Thread.sleep(2000);
            }
            catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
