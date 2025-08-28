public class PingPong extends Thread {
    private String palavra;

    public PingPong(String palavra) { this.palavra = palavra; }

    public void run() {
        for (int i = 0; i < 5; i++) {
            System.out.print(palavra + " ");
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }

    public static void main(String[] args) {
        System.out.println("Iniciando threads");

        var ping = new PingPong("ping");
        var pong = new PingPong("pong");

        ping.start();
        pong.start();
        try {
            ping.join();
            pong.join();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        System.out.println("\nFinalizando threads");
    }
}