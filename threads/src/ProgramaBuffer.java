public class ProgramaBuffer {
    public static void main(String[] args) {
        var buffer = new Buffer();

        var produtor = new ProdutorBuffer(buffer);
        var consumidor = new ConsumidorBuffer(buffer);

        produtor.start();
        consumidor.start();
    }
}
